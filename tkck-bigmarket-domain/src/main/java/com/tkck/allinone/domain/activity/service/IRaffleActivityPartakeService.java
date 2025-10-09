package com.tkck.allinone.domain.activity.service;

import com.tkck.allinone.domain.activity.model.entity.PartakeRaffleActivityEntity;
import com.tkck.allinone.domain.activity.model.entity.UserRaffleOrderEntity;

public interface IRaffleActivityPartakeService {
    /**
     * 创建订单
     * @param partakeRaffleActivityEntity
     * @return
     */

        UserRaffleOrderEntity createOrder(PartakeRaffleActivityEntity partakeRaffleActivityEntity);

    UserRaffleOrderEntity createOrder(String userId, Long activityId);
}
