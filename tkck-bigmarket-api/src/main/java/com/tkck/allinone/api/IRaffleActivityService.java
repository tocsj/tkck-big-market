package com.tkck.allinone.api;

import com.tkck.allinone.api.DTO.ActivityDrawRequestDTO;
import com.tkck.allinone.api.DTO.ActivityDrawResponseDTO;
import com.tkck.allinone.api.DTO.UserActivityAccountRequestDTO;
import com.tkck.allinone.api.DTO.UserActivityAccountResponseDTO;
import com.tkck.allinone.types.model.Response;

public interface IRaffleActivityService {
    /**
     * 活动装配，数据预热缓存
     *
     * @param activityId 活动ID
     * @return 装配结果
     */
    Response<Boolean> armory(Long activityId);

    /**
     * 活动抽奖接口
     *
     * @param request 请求对象
     * @return 返回结果
     */
    Response<ActivityDrawResponseDTO> draw(ActivityDrawRequestDTO request);

    Response<Boolean> calendarSignRebate(String userId);

    Response<Boolean> isCalendarSignRebate(String userId);

    Response<UserActivityAccountResponseDTO> queryUserActivityAccount(UserActivityAccountRequestDTO request);
}
