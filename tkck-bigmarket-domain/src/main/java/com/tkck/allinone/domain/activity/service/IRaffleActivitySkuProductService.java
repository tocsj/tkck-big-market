package com.tkck.allinone.domain.activity.service;

import com.tkck.allinone.domain.activity.model.entity.SkuProductEntity;

import java.util.List;

public interface IRaffleActivitySkuProductService {
    public List<SkuProductEntity> queryRaffleActivitySkuProductList(Long activityId);
}
