package com.tkck.allinone.domain.activity.service;


import com.tkck.allinone.domain.activity.model.entity.ActivityAccountEntity;
import com.tkck.allinone.domain.activity.model.entity.SkuRechargeEntity;

/**
 *
 * @description 抽奖活动订单接口
 * @create 2024-03-16 08:38
 */
public interface IRaffleActivityAccountQuotaService {



    String createOrder(SkuRechargeEntity skuRechargeEntity);


    Integer queryRaffleActivityAccountDayPartakeCount(Long activityId, String userId);

    /**
     * 查询活动账户额度「总、月、日」
     *
     * @param activityId 活动ID
     * @param userId     用户ID
     * @return 账户实体
     */
    ActivityAccountEntity queryActivityAccountEntity(Long activityId, String userId);

    Integer queryRaffleActivityAccountPartakeCount(Long activityId, String userId);
}
