package com.tkck.allinone.domain.strategy.service.armory;

import com.tkck.allinone.domain.strategy.model.entity.StrategyAwardEntity;

import java.util.List;

public interface IStrategyDispatch {
    /**
     * 装配抽奖策略配置「触发的时机可以为活动审核通过后进行调用」
     *
     * @param strategyId 策略ID
     * @return 装配结果
     */

     boolean assembleLotteryStrategy(Long strategyId);



}
