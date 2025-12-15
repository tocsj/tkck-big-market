package com.tkck.allinone.api;


import com.tkck.allinone.types.model.Response;

/**
 * @author Fuzhengwei bugstack.cn @小傅哥
 * @description DCC 动态配置中心
 * @create 2024-07-13 08:58
 */
public interface IDCCService {

    Response<Boolean> updateConfig(String key, String value);

}
