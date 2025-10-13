package com.tkck.allinone.domain.strategy.service;

import com.tkck.allinone.domain.strategy.model.vo.RuleWeightVO;

import java.util.List;
import java.util.Map;

public interface IRaffleRule {
    Map<String, Integer> queryAwardRuleLockCount(String[] treeIds);


    List<RuleWeightVO> queryAwardRuleWeightByActivityId(Long activityId);
}
