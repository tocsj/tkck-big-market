package com.tkck.allinone.domain.strategy.service.rule.tree.factory;


import com.tkck.allinone.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.tkck.allinone.domain.strategy.model.vo.RuleTreeVO;
import com.tkck.allinone.domain.strategy.service.rule.tree.ILogicTreeNode;
import com.tkck.allinone.domain.strategy.service.rule.tree.engine.IDecisionTreeEngine;
import com.tkck.allinone.domain.strategy.service.rule.tree.engine.impl.DecisionTreeEngine;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;

/**
 * 工厂
 */
@Service
public class DefaultTreeFactory {
    @Resource
    private final Map<String, ILogicTreeNode> logicTreeNodeGroup;

    public DefaultTreeFactory(Map<String, ILogicTreeNode> logicTreeNodeGroup) {
        this.logicTreeNodeGroup = logicTreeNodeGroup;
    }
    public IDecisionTreeEngine openLogicTree(RuleTreeVO ruleTreeVO){
        return new DecisionTreeEngine(logicTreeNodeGroup, ruleTreeVO);
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TreeActionEntity{
        private RuleLogicCheckTypeVO ruleLogicCheckTypeVO;
        private StrategyAwardData  strategyAwardData;
    }


    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class StrategyAwardData{
        private Integer awardId;
        private String  awardRuleValue;
    }
}
