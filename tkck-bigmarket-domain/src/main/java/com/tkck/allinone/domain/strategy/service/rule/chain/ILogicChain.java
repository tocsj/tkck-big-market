package com.tkck.allinone.domain.strategy.service.rule.chain;

public interface ILogicChain extends ILogicChainArmory{
    /**
     *
     * @param userId
     * @param strategyId
     * @return
     */
    Integer logic(String userId, Long strategyId);


}
