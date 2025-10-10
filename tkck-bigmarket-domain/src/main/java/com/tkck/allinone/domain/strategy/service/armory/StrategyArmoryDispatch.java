package com.tkck.allinone.domain.strategy.service.armory;

import com.tkck.allinone.domain.strategy.model.entity.StrategyAwardEntity;
import com.tkck.allinone.domain.strategy.model.entity.StrategyEntity;
import com.tkck.allinone.domain.strategy.model.entity.StrategyRuleEntity;
import com.tkck.allinone.domain.strategy.repository.IStrategyRepository;
import com.tkck.allinone.types.common.Constants;
import com.tkck.allinone.types.enums.ResponseCode;
import com.tkck.allinone.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.security.SecureRandom;
import java.util.*;

@Service
@Slf4j
public class StrategyArmoryDispatch implements IStrategyArmory, IStrategyDispatch{
    @Resource
    private IStrategyRepository strategyRepository;

    @Override
    public boolean assembleLotteryStrategy(Long strategyId) {
        //1.查询策略配置
        List<StrategyAwardEntity> strategyAwardEntityList = strategyRepository.queryStrategyAwardList(strategyId);
        //库存装配
        for(StrategyAwardEntity strategyAward:strategyAwardEntityList){
            Integer awardId = strategyAward.getAwardId();
            Integer awardCount = strategyAward.getAwardCount();
            cacheStrategyAwardCount(strategyId, awardId, awardCount);
        }
        //3.默认奖品配置
        assembleLotteryStrategy( ""+strategyId, strategyAwardEntityList);

        //4.权重奖品配置
       StrategyEntity strategyEntity = strategyRepository.queryStrategyEntityByStrategyId(strategyId);
       String ruleWeight=strategyEntity.getRuleWeight();
       if(ruleWeight== null)return true;
       StrategyRuleEntity ruleEntity = strategyRepository.queryStrategyRuleEntityByStrategyId(strategyId,ruleWeight);
       //业务异常
        if (null == ruleEntity) {
            throw new AppException(ResponseCode.STRATEGY_RULE_WEIGHT_IS_NULL.getCode(), ResponseCode.STRATEGY_RULE_WEIGHT_IS_NULL.getInfo());
        }
        Map<String, List<Integer>> ruleWeightValueMap = ruleEntity.getRuleWeightValues();
        Set<String> keys = ruleWeightValueMap.keySet();
        for (String key : keys) {
            List<Integer> ruleWeightValues = ruleWeightValueMap.get(key);
            ArrayList<StrategyAwardEntity> strategyAwardEntitiesClone = new ArrayList<>(strategyAwardEntityList);
            strategyAwardEntitiesClone.removeIf(entity -> !ruleWeightValues.contains(entity.getAwardId()));
            assembleLotteryStrategy(String.valueOf(strategyId).concat("_").concat(key), strategyAwardEntitiesClone);
        }

        return true;




    }

    @Override
    public boolean assembleLotteryStrategyByActivityId(Long activityId) {
        Long strategyId=strategyRepository.queryStrategyIdByActivityId(activityId);
        return assembleLotteryStrategy(strategyId);
    }

    private void cacheStrategyAwardCount(Long strategyId, Integer awardId, Integer awardCount) {
        String cacheKey = Constants.RedisKey.STRATEGY_AWARD_COUNT_KEY + strategyId + Constants.UNDERLINE + awardId;
        strategyRepository.cacheStrategyAwardCount(cacheKey, awardCount);
    }


    private void assembleLotteryStrategy(String key, List<StrategyAwardEntity> strategyAwardEntityList){
        //1.找到最小概率
        Double v = strategyAwardEntityList.stream()
                .map(StrategyAwardEntity::getAwardRate)
                .min(Double::compareTo)
                .orElse(0.0);
        //2.找到概率总和
        Optional<Double> totalAwardRate = strategyAwardEntityList.stream()
                .map(StrategyAwardEntity::getAwardRate)
                .reduce(Double::sum);
        //3.用总和除以最小概率，得到总数
        Integer rateCount = (int) (totalAwardRate.get() / v);
        //4.填充arraylist
        ArrayList<Integer> strategyAwardSearchTables= new ArrayList<>(rateCount);
        for (StrategyAwardEntity s : strategyAwardEntityList) {
            Integer id = s.getAwardId();
            Double awardRate = s.getAwardRate();
            Integer awardCount = (int) (awardRate/totalAwardRate.get() * rateCount);
            for (int i = 0; i < awardCount; i++){
                strategyAwardSearchTables.add(id);
            }

        }
        //5.乱序
        Collections.shuffle(strategyAwardSearchTables);
        //6.构建hashmap用于映射奖励
        HashMap<Integer,Integer> shuffleStrategyAwardSearchTables= new HashMap<>(strategyAwardSearchTables.size());
        for (int i = 0; i < strategyAwardSearchTables.size(); i++) {
            shuffleStrategyAwardSearchTables.put(i, strategyAwardSearchTables.get(i));
        }
        //7.存储到redis
        strategyRepository.storeStrategySearchTables(key,rateCount,shuffleStrategyAwardSearchTables);

    }



    @Override
    public Integer getRandomAwardId(Long strategyId) {
        // 分布式部署下，不一定为当前应用做的策略装配。也就是值不一定会保存到本应用，而是分布式应用，所以需要从 Redis 中获取。
        int rateRange = strategyRepository.getRateRange(strategyId);
        // 通过生成的随机值，获取概率值奖品查找表的结果
        return strategyRepository.getStrategyAwardAssemble(strategyId+"", new SecureRandom().nextInt(rateRange));

    }

    @Override
    public Integer getRandomAwardId(Long strategyId, String ruleWeightValue) {
        String key = String.valueOf(strategyId).concat("_").concat(ruleWeightValue);
        // 分布式部署下，不一定为当前应用做的策略装配。也就是值不一定会保存到本应用，而是分布式应用，所以需要从 Redis 中获取。
        int rateRange = strategyRepository.getRateRange(key);
        // 通过生成的随机值，获取概率值奖品查找表的结果
        return strategyRepository.getStrategyAwardAssemble(key, new SecureRandom().nextInt(rateRange));

    }

    @Override
    public Boolean subtractionAwardStock(Long strategyId, Integer awardId, Date endDateTime) {
        String cacheKey = Constants.RedisKey.STRATEGY_AWARD_COUNT_KEY + strategyId + Constants.UNDERLINE + awardId;
        return strategyRepository.subtractionAwardStock(cacheKey, endDateTime);
    }

}
