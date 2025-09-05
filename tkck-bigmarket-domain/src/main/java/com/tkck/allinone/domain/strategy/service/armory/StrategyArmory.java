package com.tkck.allinone.domain.strategy.service.armory;

import com.tkck.allinone.domain.strategy.model.entity.StrategyAwardEntity;
import com.tkck.allinone.domain.strategy.repository.IStrategyRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.security.SecureRandom;
import java.util.*;

@Service
@Slf4j
public class StrategyArmory implements IStrategyArmory{
    @Resource
    private IStrategyRepository strategyRepository;


    @Override
    public void assembleLotteryStrategy(Long strategyId) {
        //1.查询策略配置
        List<StrategyAwardEntity> strategyAwardEntityList = strategyRepository.queryStrategyAwardList(strategyId);
        //2.找到最小概率
        Double v = strategyAwardEntityList.stream()
                .map(StrategyAwardEntity::getAwardRate)
                .min(Double::compareTo)
                .orElse(0.0);
        //3.找到概率总和
        Optional<Double> totalAwardRate = strategyAwardEntityList.stream()
                .map(StrategyAwardEntity::getAwardRate)
                .reduce(Double::sum);
        //4.用总和除以最小概率，得到总数
        Integer rateCount = (int) (totalAwardRate.get() / v);
        //5.填充arraylist
        ArrayList<Integer> strategyAwardSearchTables= new ArrayList<>(rateCount);
        for (StrategyAwardEntity s : strategyAwardEntityList) {
            Integer id = s.getAwardId();
            Double awardRate = s.getAwardRate();
            Integer awardCount = (int) (awardRate * rateCount);
            for (int i = 0; i < awardCount; i++){
                strategyAwardSearchTables.add(id);
            }

        }
        //6.乱序
        Collections.shuffle(strategyAwardSearchTables);
        //7.构建hashmap用于映射奖励
        HashMap<Integer,Integer> shuffleStrategyAwardSearchTables= new HashMap<>(strategyAwardSearchTables.size());
        for (int i = 0; i < strategyAwardSearchTables.size(); i++) {
            shuffleStrategyAwardSearchTables.put(i, strategyAwardSearchTables.get(i));
        }
        //8.存储到redis
        strategyRepository.storeStrategySearchTables(strategyId,rateCount,shuffleStrategyAwardSearchTables);

    }

    @Override
    public Integer getRandomAwardId(Long strategyId) {
        // 分布式部署下，不一定为当前应用做的策略装配。也就是值不一定会保存到本应用，而是分布式应用，所以需要从 Redis 中获取。
        int rateRange = strategyRepository.getRateRange(strategyId);
        // 通过生成的随机值，获取概率值奖品查找表的结果
        return strategyRepository.getStrategyAwardAssemble(strategyId, new SecureRandom().nextInt(rateRange));

    }
}
