package com.tkck.allinone.domain.credit.repository;

import com.tkck.allinone.domain.credit.model.aggregate.TradeAggregate;
import com.tkck.allinone.domain.credit.model.entity.CreditAccountEntity;

public interface ICreditRepository {

    void saveUserCreditTradeOrder(TradeAggregate tradeAggregate);

    CreditAccountEntity queryUserCreditAccount(String userId);
}
