package com.tkck.allinone.infrastructure.persistent.repository;

import com.tkck.allinone.domain.strategy.model.entity.StrategyAwardEntity;
import com.tkck.allinone.domain.strategy.repository.IStrategyRepository;
import com.tkck.allinone.infrastructure.persistent.dao.IStrategyAwardDao;
import com.tkck.allinone.infrastructure.persistent.po.StrategyAward;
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
    public void storeStrategySearchTables(Long strategyId, Integer rateCount, HashMap<Integer, Integer> shuffleStrategyAwardSearchTables) {
        // 1. 存储抽奖策略范围值，如10000，用于生成1000以内的随机数
        redisService.setValue(Constants.RedisKey.STRATEGY_RATE_RANGE_KEY + strategyId, rateCount);
        // 2. 存储概率查找表
        Map<Integer, Integer> cacheRateTable = redisService.getMap(Constants.RedisKey.STRATEGY_RATE_TABLE_KEY + strategyId);
        cacheRateTable.putAll(shuffleStrategyAwardSearchTables);

    }

    @Override
    public Integer getStrategyAwardAssemble(Long strategyId, Integer rateKey) {
        RMap<Integer, Integer> map = redisService.getMap(Constants.RedisKey.STRATEGY_RATE_TABLE_KEY + strategyId);
        return map.get(rateKey);
    }



    @Override
    public int getRateRange(Long strategyId) {
        return redisService.getValue(Constants.RedisKey.STRATEGY_RATE_RANGE_KEY + strategyId);
    }


}
