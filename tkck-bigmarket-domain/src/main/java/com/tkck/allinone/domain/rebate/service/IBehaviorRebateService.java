package com.tkck.allinone.domain.rebate.service;

import com.tkck.allinone.domain.rebate.model.entity.BehaviorEntity;

import java.util.List;

public interface IBehaviorRebateService {
    List<String> createOrder(BehaviorEntity behaviorEntity);
}
