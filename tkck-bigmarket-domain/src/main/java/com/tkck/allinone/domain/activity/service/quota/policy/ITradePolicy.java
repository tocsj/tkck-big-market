package com.tkck.allinone.domain.activity.service.quota.policy;

import com.tkck.allinone.domain.activity.model.aggregate.CreateQuotaOrderAggregate;

public interface ITradePolicy {
    void trade(CreateQuotaOrderAggregate createQuotaOrderAggregate);
}
