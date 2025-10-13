package com.tkck.allinone.domain.rebate.repository;

import com.tkck.allinone.domain.rebate.model.aggregate.BehaviorRebateAggregate;
import com.tkck.allinone.domain.rebate.model.entity.BehaviorRebateOrderEntity;
import com.tkck.allinone.domain.rebate.model.valobj.DailyBehaviorRebateVO;

import java.util.List;

public interface IBehaviorRebateRepository {
    void saveUserRebateRecord(String userId, List<BehaviorRebateAggregate> behaviorRebateAggregates);

    List<DailyBehaviorRebateVO> queryDailyBehaviorRebateConfig(String code);

    List<BehaviorRebateOrderEntity> queryOrderByOutBusinessNo(String userId, String outBusinessNo);
}
