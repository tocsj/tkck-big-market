package com.tkck.allinone.infrastructure.persistent.repository;

import com.tkck.allinone.domain.strategy.model.entity.StrategyAwardEntity;
import com.tkck.allinone.domain.strategy.model.entity.StrategyEntity;
import com.tkck.allinone.domain.strategy.model.entity.StrategyRuleEntity;
import com.tkck.allinone.domain.strategy.model.vo.StrategyAwardRuleModelVO;
import com.tkck.allinone.domain.strategy.repository.IStrategyRepository;
import com.tkck.allinone.infrastructure.persistent.dao.IStrategyAwardDao;
import com.tkck.allinone.infrastructure.persistent.dao.IStrategyDao;
import com.tkck.allinone.infrastructure.persistent.dao.IStrategyRuleDao;
import com.tkck.allinone.infrastructure.persistent.po.Strategy;
import com.tkck.allinone.infrastructure.persistent.po.StrategyAward;
import com.tkck.allinone.infrastructure.persistent.po.StrategyRule;
import com.tkck.allinone.infrastructure.persistent.redis.IRedisService;
import com.tkck.allinone.types.common.Constants;
import org.redisson.api.RMap;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class StrategyRepository implements IStrategyRepository {
    @Resource
    private IStrategyDao strategyDao;
    @Resource
    private IStrategyRuleDao strategyRuleDao;
    @Resource
    private IStrategyAwardDao strategyAwardDao;
    @Resource
    private IRedisService  redisService;
    @Override
    public List<StrategyAwardEntity> queryStrategyAwardList(Long strategyId) {
        String cacheKey = Constants.RedisKey.STRATEGY_AWARD_KEY + strategyId;
        List<StrategyAwardEntity> strategyAwardEntityList = redisService.getValue(cacheKey);
        if(strategyAwardEntityList == null|| strategyAwardEntityList.isEmpty()){
            List<StrategyAward> strategyAwards = strategyAwardDao.queryStrategyAwardList(strategyId);
            strategyAwardEntityList = new ArrayList<>(strategyAwards.size());
            for (StrategyAward strategyAward : strategyAwards) {
                strategyAwardEntityList.add(StrategyAwardEntity.builder()
                        .strategyId(strategyAward.getStrategyId())
                        .awardId(strategyAward.getAwardId())
                        .awardRate(strategyAward.getAwardRate())
                        .awardCount(strategyAward.getAwardCount())
                        .awardCountSurplus(strategyAward.getAwardCountSurplus())
                        .build());

            }
            redisService.setValue(cacheKey, strategyAwardEntityList);

        }
        return strategyAwardEntityList;

    }

    @Override
    public void storeStrategySearchTables(String key, Integer rateCount, HashMap<Integer, Integer> shuffleStrategyAwardSearchTables) {
        // 1. 存储抽奖策略范围值，如10000，用于生成1000以内的随机数
        redisService.setValue(Constants.RedisKey.STRATEGY_RATE_RANGE_KEY+ key, rateCount);
        // 2. 存储概率查找表
        Map<Integer, Integer> cacheRateTable = redisService.getMap(Constants.RedisKey.STRATEGY_RATE_TABLE_KEY+key);
        cacheRateTable.putAll(shuffleStrategyAwardSearchTables);

    }

    @Override
    public Integer getStrategyAwardAssemble(String strategyId, Integer rateKey) {
        RMap<Integer, Integer> map = redisService.getMap(Constants.RedisKey.STRATEGY_RATE_TABLE_KEY + strategyId);
        return map.get(rateKey);
    }



    @Override
    public int getRateRange(Long strategyId) {
        return redisService.getValue(Constants.RedisKey.STRATEGY_RATE_RANGE_KEY + strategyId);
    }

    @Override
    public int getRateRange(String key) {
        return redisService.getValue(Constants.RedisKey.STRATEGY_RATE_RANGE_KEY + key);
    }

    @Override
    public StrategyEntity queryStrategyEntityByStrategyId(Long strategyId) {
        //1.如果缓存中存在，则返回缓存中的数据
        String cacheKey = Constants.RedisKey.STRATEGY_KEY + strategyId;
        StrategyEntity strategyEntity = redisService.getValue(cacheKey);
        if(strategyEntity != null){
            return strategyEntity;
        }
        Strategy strategy = strategyDao.queryStrategyEntityByStrategyId(strategyId);
        strategyEntity = StrategyEntity.builder()
                .strategyId(strategy.getStrategyId())
                .strategyDesc(strategy.getStrategyDesc())
                .ruleModels(strategy.getRuleModels())
                .build();
        redisService.setValue(cacheKey, strategyEntity);
        return strategyEntity;
    }

    @Override
    public StrategyRuleEntity queryStrategyRuleEntityByStrategyId(Long strategyId,String key) {
        //1.如果缓存中存在，则返回缓存中的数据
        String cacheKey = Constants.RedisKey.STRATEGY_Rule_KEY + strategyId;
        StrategyRuleEntity strategyRuleEntity = redisService.getValue(cacheKey);
        if(strategyRuleEntity != null){
            return strategyRuleEntity;
        }
        StrategyRule strategyRule = strategyRuleDao.queryStrategyRuleByStrategyId(strategyId,key);
         strategyRuleEntity=StrategyRuleEntity.builder()
                .strategyId(strategyRule.getStrategyId())
                .ruleType(strategyRule.getRuleType())
                .ruleModel(strategyRule.getRuleModel())
                .ruleValue(strategyRule.getRuleValue())
                .ruleDesc(strategyRule.getRuleDesc())
                .build();
        redisService.setValue(cacheKey, strategyRuleEntity);
        return strategyRuleEntity;
    }

    @Override
    public String queryStrategyRuleValue(Long strategyId, Integer awardId, String ruleModel) {
        StrategyRule strategyRule=new StrategyRule();
        strategyRule.setStrategyId(strategyId);
        strategyRule.setAwardId(awardId);
        strategyRule.setRuleModel(ruleModel);
        return strategyRuleDao.queryStrategyRuleValue(strategyRule);

    }

    @Override
    public String queryStrategyRuleValue(Long strategyId, String ruleModel) {
        return queryStrategyRuleValue(strategyId,null, ruleModel);
    }

    @Override
    public StrategyAwardRuleModelVO queryStrategyAwardRuleModelVO(Long strategyId, Integer awardId) {
        StrategyAward strategyAward=new StrategyAward();
        strategyAward.setStrategyId(strategyId);
        strategyAward.setAwardId(awardId);
        String  ruleModels=strategyAwardDao.queryStrategyAwardRuleModels(strategyAward);
        return StrategyAwardRuleModelVO.builder().ruleModels(ruleModels).build();
    }


}
