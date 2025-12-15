package com.tkck.allinone.trigger.http;

import com.alibaba.fastjson.JSON;
import com.tkck.allinone.api.DTO.LoginRequestDTO;
import com.tkck.allinone.api.ILoginService;
import com.tkck.allinone.domain.activity.model.entity.UserEntity;
import com.tkck.allinone.domain.activity.repository.IActivityRepository;
import com.tkck.allinone.types.enums.ResponseCode;
import com.tkck.allinone.types.model.Response;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.web.bind.annotation.*;


import javax.annotation.Resource;

@Slf4j
@RestController()
@CrossOrigin("${app.config.cross-origin}")
@RequestMapping("/api/${app.config.api-version}/raffle/login/")
@DubboService(version = "1.0")
public class LoginController implements ILoginService {

    @Resource
    private IActivityRepository activityRepository;
    @RequestMapping(value = "login", method = RequestMethod.POST)
    public Response<Boolean> login(@RequestBody LoginRequestDTO request) {
        log.info("登录开始 request：{}", JSON.toJSONString( request));
        if(request.getUserName()==null||request.getPassword()==null){
            return Response.<Boolean>builder()
                    .code(ResponseCode.UN_ERROR.getCode())
                    .info(ResponseCode.UN_ERROR.getInfo())
                    .data(false)
                    .build();
        }
        UserEntity userEntity =activityRepository.queryUserById(request.getUserName());
        if(userEntity==null){
            log.error("用户不存在 userId:{}", request.getUserName());
            return Response.<Boolean>builder()
                    .code(ResponseCode.UN_ERROR.getCode())
                    .info(ResponseCode.UN_ERROR.getInfo())
                    .data(false)
                    .build();
        }
        if(userEntity.getPassword().equals(request.getPassword())){
            log.info("登录成功 userId:{}", request.getUserName());
            return Response.<Boolean>builder()
                    .code(ResponseCode.SUCCESS.getCode())
                    .info(ResponseCode.SUCCESS.getInfo())
                    .data(true)
                    .build();
        }
        log.error("密码错误 userId:{}", request.getUserName());
        return Response.<Boolean>builder()
                .code(ResponseCode.UN_ERROR.getCode())
                .info(ResponseCode.UN_ERROR.getInfo())
                .data(false)
                .build();
    }
}
