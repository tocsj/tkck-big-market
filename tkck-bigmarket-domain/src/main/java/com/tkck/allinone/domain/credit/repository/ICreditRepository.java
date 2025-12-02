package com.tkck.allinone.domain.credit.repository;

import com.tkck.allinone.domain.credit.model.aggregate.TradeAggregate;

public interface ICreditRepository {

    void saveUserCreditTradeOrder(TradeAggregate tradeAggregate);
}
