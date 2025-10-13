package com.tkck.allinone.domain.strategy.repository;

import com.tkck.allinone.domain.strategy.model.entity.StrategyAwardEntity;
import com.tkck.allinone.domain.strategy.model.entity.StrategyEntity;
import com.tkck.allinone.domain.strategy.model.entity.StrategyRuleEntity;
import com.tkck.allinone.domain.strategy.model.vo.RuleTreeVO;
import com.tkck.allinone.domain.strategy.model.vo.RuleWeightVO;
import com.tkck.allinone.domain.strategy.model.vo.StrategyAwardRuleModelVO;
import com.tkck.allinone.domain.strategy.model.vo.StrategyAwardStockKeyVO;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 策略仓储接口
 */
public interface IStrategyRepository {
    List<StrategyAwardEntity> queryStrategyAwardList(Long strategyId);

    void storeStrategySearchTables(String key, Integer rateCount, HashMap<Integer, Integer> shuffleStrategyAwardSearchTables);

    Integer getStrategyAwardAssemble(String strategyId, Integer rateKey);

    int getRateRange(Long strategyId);

    int getRateRange(String key);

    StrategyEntity queryStrategyEntityByStrategyId(Long strategyId);

    StrategyRuleEntity queryStrategyRuleEntityByStrategyId(Long strategyId,String ruleWeight);

    String queryStrategyRuleValue(Long strategyId, Integer awardId, String ruleModel);

    String queryStrategyRuleValue(Long strategyId, String ruleModel);

    StrategyAwardRuleModelVO queryStrategyAwardRuleModelVO(Long strategyId, Integer awardId);

    RuleTreeVO queryRuleTreeVOByTreeId(String treeLock);

    void cacheStrategyAwardCount(String cacheKey, Integer awardCount);

    Boolean subtractionAwardStock(String cacheKey);

    Boolean subtractionAwardStock(String cacheKey, Date endTime);

    void awardStockConsumeSendQueue(StrategyAwardStockKeyVO build);

    StrategyAwardStockKeyVO takeQueueValue();

    void updateStrategyAwardStock(Long strategyId, Integer awardId);

    StrategyAwardEntity queryStrategyAwardEntity(Long strategyId, Integer awardId);

    Long queryStrategyIdByActivityId(Long activityId);

    Long queryStrategyAwardCount(String userId, Long strategyId);

    Map<String, Integer> queryAwardRuleLockCount(String[] treeIds);

    List<RuleWeightVO> queryStrategyRuleWeight(Long strategyId);

    Integer queryActivityAccountTotalUseCount(String userId, Long strategyId);
}
