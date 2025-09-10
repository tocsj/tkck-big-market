package com.tkck.allinone.infrastructure.persistent.dao;

import com.tkck.allinone.domain.strategy.model.entity.StrategyRuleEntity;
import com.tkck.allinone.infrastructure.persistent.po.StrategyRule;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 策略规则dao
 */
@Mapper
public interface IStrategyRuleDao {
    List<StrategyRule> queryStrategyRuleList();

    StrategyRule queryStrategyRuleByStrategyId(Long strategyId,String key);

    String queryStrategyRuleValue(StrategyRule strategyRule);
}
