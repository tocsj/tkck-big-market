package com.tkck.allinone.domain.rebate.service;

import com.tkck.allinone.domain.rebate.model.entity.BehaviorEntity;
import com.tkck.allinone.domain.rebate.model.entity.BehaviorRebateOrderEntity;

import java.util.List;

public interface IBehaviorRebateService {
    /**
     * 行为订单
     * @param behaviorEntity
     * @return
     */
    List<String> createOrder(BehaviorEntity behaviorEntity);

    /**
     * 查询订单
     * @param userId
     * @param outBusinessNo
     * @return
     */
    List<BehaviorRebateOrderEntity> queryOrderByOutBusinessNo(String userId, String outBusinessNo);

}
