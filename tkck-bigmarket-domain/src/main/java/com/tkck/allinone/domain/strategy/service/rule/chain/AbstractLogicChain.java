package com.tkck.allinone.domain.strategy.service.rule.chain;

public abstract class AbstractLogicChain implements ILogicChain{
    private ILogicChain next;


    public ILogicChain next() {
        return next;
    }

    public ILogicChain appendNext(ILogicChain next) {
        this.next=next;
        return next;
    }

    protected abstract String ruleModel();
}
