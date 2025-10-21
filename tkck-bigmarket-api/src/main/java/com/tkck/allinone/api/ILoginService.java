package com.tkck.allinone.api;

import com.tkck.allinone.api.DTO.LoginRequestDTO;
import com.tkck.allinone.types.model.Response;

public interface ILoginService {
    /**
     * 登录接口
     *
     * @param request 登录请求对象
     * @return 登录结果
     */
    Response<Boolean> login(LoginRequestDTO request);
}
