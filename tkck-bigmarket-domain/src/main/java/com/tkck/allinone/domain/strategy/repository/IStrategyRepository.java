package com.tkck.allinone.domain.strategy.repository;

import com.tkck.allinone.domain.strategy.model.entity.StrategyAwardEntity;

import java.util.HashMap;
import java.util.List;

/**
 * 策略仓储接口
 */
public interface IStrategyRepository {
    List<StrategyAwardEntity> queryStrategyAwardList(Long strategyId);

    void storeStrategySearchTables(Long strategyId, Integer rateCount, HashMap<Integer, Integer> shuffleStrategyAwardSearchTables);

    Integer getStrategyAwardAssemble(Long strategyId, Integer rateKey);

    int getRateRange(Long strategyId);

}
