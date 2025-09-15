package com.tkck.allinone.domain.strategy.service.rule.chain;

public interface ILogicChainArmory {
    //把不对外展示的接口放在装配接口，用户实现时可以知道该使用哪个方法    ILogicChain next();

    ILogicChain appendNext(ILogicChain next);
}
