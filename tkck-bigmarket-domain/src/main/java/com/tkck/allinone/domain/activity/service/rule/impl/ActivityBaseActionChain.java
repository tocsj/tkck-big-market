package com.tkck.allinone.domain.activity.service.rule.impl;

import com.alibaba.fastjson2.JSON;
import com.tkck.allinone.domain.activity.model.entity.ActivityCountEntity;
import com.tkck.allinone.domain.activity.model.entity.ActivityEntity;
import com.tkck.allinone.domain.activity.model.entity.ActivitySkuEntity;
import com.tkck.allinone.domain.activity.service.rule.AbstractActionChain;
import com.tkck.allinone.domain.activity.service.rule.IActionChain;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component("activity_base_action")
public class ActivityBaseActionChain extends AbstractActionChain{

    @Override
    public boolean action(ActivitySkuEntity activitySkuEntity, ActivityEntity activityEntity, ActivityCountEntity activityCountEntity) {

        log.info("查询结果：{} {} {}", JSON.toJSONString(activitySkuEntity), JSON.toJSONString(activityEntity), JSON.toJSONString(activityCountEntity));
        return true;
    }
}
