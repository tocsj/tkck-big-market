package com.tkck.allinone.domain.activity.service.rule.impl;

import com.tkck.allinone.domain.activity.model.entity.ActivityCountEntity;
import com.tkck.allinone.domain.activity.model.entity.ActivityEntity;
import com.tkck.allinone.domain.activity.model.entity.ActivitySkuEntity;
import com.tkck.allinone.domain.activity.service.rule.AbstractActionChain;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.xml.ws.handler.LogicalHandler;

@Slf4j
@Component("activity_sku_stock_action")
public class ActivitySkuStockActionChain extends AbstractActionChain {
    @Override
    public boolean action(ActivitySkuEntity activitySkuEntity, ActivityEntity activityEntity, ActivityCountEntity activityCountEntity) {
        log.info("ActivitySkuStockActionChain");
        return true;
    }
}
