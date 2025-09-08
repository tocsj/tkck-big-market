package com.tkck.allinone.infrastructure.persistent.dao;

import com.tkck.allinone.domain.strategy.model.entity.StrategyAwardEntity;
import com.tkck.allinone.domain.strategy.model.entity.StrategyEntity;
import com.tkck.allinone.infrastructure.persistent.po.Strategy;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 策略dao
 */
@Mapper
public interface IStrategyDao {
    List<Strategy> queryStrategyList();


    Strategy queryStrategyEntityByStrategyId(Long strategyId);
}
