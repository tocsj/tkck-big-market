package com.tkck.allinone.domain.strategy.service.armory;

import com.tkck.allinone.domain.strategy.model.entity.StrategyAwardEntity;

import java.util.Date;
import java.util.List;

public interface IStrategyDispatch {

    /**
     * 获取抽奖策略装配的随机结果
     *
     * @param strategyId 策略ID
     * @return 抽奖结果
     */
    Integer getRandomAwardId(Long strategyId);

    Integer getRandomAwardId(Long strategyId,String ruleWeightValue);

    Boolean subtractionAwardStock(Long strategyId, Integer awardId ,Date endDateTime);





}
