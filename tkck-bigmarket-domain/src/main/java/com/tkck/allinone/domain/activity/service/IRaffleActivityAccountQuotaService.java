package com.tkck.allinone.domain.activity.service;


import com.tkck.allinone.domain.activity.model.entity.SkuRechargeEntity;

/**
 *
 * @description 抽奖活动订单接口
 * @create 2024-03-16 08:38
 */
public interface IRaffleActivityAccountQuotaService {



    String createOrder(SkuRechargeEntity skuRechargeEntity);


    Integer queryRaffleActivityAccountDayPartakeCount(Long activityId, String userId);
}
