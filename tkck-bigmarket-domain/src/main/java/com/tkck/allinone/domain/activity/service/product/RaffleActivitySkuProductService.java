package com.tkck.allinone.domain.activity.service.product;

import com.tkck.allinone.domain.activity.model.entity.SkuProductEntity;
import com.tkck.allinone.domain.activity.repository.IActivityRepository;
import com.tkck.allinone.domain.activity.service.IRaffleActivitySkuProductService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class RaffleActivitySkuProductService implements IRaffleActivitySkuProductService {

    @Resource
    private IActivityRepository activityRepository;
    @Override
    public List<SkuProductEntity> queryRaffleActivitySkuProductList(Long activityId) {
        return activityRepository.querySkuProductEntityListByActivityId(activityId);
    }
}
