package com.tkck.allinone.domain.strategy.service.rule.tree.impl;

import com.tkck.allinone.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.tkck.allinone.domain.strategy.service.rule.tree.ILogicTreeNode;
import com.tkck.allinone.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 兜底奖品处理节点
 */
@Slf4j
@Component("rule_luck_award")
public class RuleLuckAwardLogicTreeNode implements ILogicTreeNode {
    @Override
    public DefaultTreeFactory.TreeActionEntity logic(String userId, Long strategyId, Integer awardId) {

        return DefaultTreeFactory.TreeActionEntity.builder()
                .ruleLogicCheckTypeVO(RuleLogicCheckTypeVO.TAKE_OVER)
                .strategyAwardData(DefaultTreeFactory.StrategyAwardData.builder()
                        .awardId(101)
                        .awardRuleValue("1-100随即积分")
                        .build())
                .build();
    }
}
