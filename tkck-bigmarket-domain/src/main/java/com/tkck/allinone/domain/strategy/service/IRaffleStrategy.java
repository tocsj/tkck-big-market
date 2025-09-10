package com.tkck.allinone.domain.strategy.service;

import com.tkck.allinone.domain.strategy.model.entity.RaffleAwardEntity;
import com.tkck.allinone.domain.strategy.model.entity.RaffleFactorEntity;

/**
 * 抽奖策略接口
 */
public interface IRaffleStrategy {


    RaffleAwardEntity performRaffle(RaffleFactorEntity raffleFactorEntity);
}
