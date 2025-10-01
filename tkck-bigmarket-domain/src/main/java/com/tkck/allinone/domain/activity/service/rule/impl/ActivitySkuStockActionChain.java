package com.tkck.allinone.domain.activity.service.rule.impl;

import com.tkck.allinone.domain.activity.model.entity.ActivityCountEntity;
import com.tkck.allinone.domain.activity.model.entity.ActivityEntity;
import com.tkck.allinone.domain.activity.model.entity.ActivitySkuEntity;
import com.tkck.allinone.domain.activity.model.valobj.ActivitySkuStockKeyVO;
import com.tkck.allinone.domain.activity.repository.IActivityRepository;
import com.tkck.allinone.domain.activity.service.armory.IActivityDispatch;
import com.tkck.allinone.domain.activity.service.rule.AbstractActionChain;
import com.tkck.allinone.types.enums.ResponseCode;
import com.tkck.allinone.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.xml.ws.handler.LogicalHandler;

@Slf4j
@Component("activity_sku_stock_action")
public class ActivitySkuStockActionChain extends AbstractActionChain {
    @Resource
    private IActivityDispatch activityDispatch;

    @Resource
    private IActivityRepository activityRepository;

    @Override
    public boolean action(ActivitySkuEntity activitySkuEntity, ActivityEntity activityEntity, ActivityCountEntity activityCountEntity) {
        log.info("活动责任链-商品库存处理【有效期、状态、库存(sku)】开始。sku:{} activityId:{}", activitySkuEntity.getSku(), activityEntity.getActivityId());
        boolean status =activityDispatch.subtractionActivitySkuStock(activitySkuEntity.getSku(), activityEntity.getEndDateTime());
        if (status) {
            log.info("活动责任链-商品库存处理【有效期、状态、库存(sku)】成功。sku:{} activityId:{}", activitySkuEntity.getSku(), activityEntity.getActivityId());

            // 写入延迟队列，延迟消费更新库存记录
            activityRepository.activitySkuStockConsumeSendQueue(ActivitySkuStockKeyVO.builder()
                    .sku(activitySkuEntity.getSku())
                    .activityId(activityEntity.getActivityId())
                    .build());

            return true;
        }

        throw new AppException(ResponseCode.ACTIVITY_SKU_STOCK_ERROR.getCode(), ResponseCode.ACTIVITY_SKU_STOCK_ERROR.getInfo());

    }
}
