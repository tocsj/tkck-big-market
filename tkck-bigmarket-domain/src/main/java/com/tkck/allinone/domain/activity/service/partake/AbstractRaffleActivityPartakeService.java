package com.tkck.allinone.domain.activity.service.partake;

import com.tkck.allinone.domain.activity.model.aggregate.CreatePartakeOrderAggregate;
import com.tkck.allinone.domain.activity.model.entity.ActivityEntity;
import com.tkck.allinone.domain.activity.model.entity.PartakeRaffleActivityEntity;
import com.tkck.allinone.domain.activity.model.entity.UserRaffleOrderEntity;
import com.tkck.allinone.domain.activity.model.valobj.ActivityStateVO;
import com.tkck.allinone.domain.activity.model.valobj.UserRaffleOrderStateVO;
import com.tkck.allinone.domain.activity.repository.IActivityRepository;
import com.tkck.allinone.domain.activity.service.IRaffleActivityPartakeService;
import com.tkck.allinone.types.enums.ResponseCode;
import com.tkck.allinone.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;

@Slf4j
public abstract class AbstractRaffleActivityPartakeService implements IRaffleActivityPartakeService {

    protected final IActivityRepository activityRepository;

    public AbstractRaffleActivityPartakeService(IActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    @Override
    public UserRaffleOrderEntity createOrder(PartakeRaffleActivityEntity partakeRaffleActivityEntity) {
        //0.基础信息
        String userId = partakeRaffleActivityEntity.getUserId();
        Long activityId = partakeRaffleActivityEntity.getActivityId();
        Date currentDate = new Date();

        //1.校验活动
        ActivityEntity activityEntity = activityRepository.queryRaffleActivityByActivityId(activityId);
        //1.1 是否开放
        if (!activityEntity.getState().equals(ActivityStateVO.open)) {
            log.error("活动未开启：{}", activityId);
            throw new AppException(ResponseCode.ACTIVITY_STATE_ERROR.getCode(), ResponseCode.ACTIVITY_STATE_ERROR.getInfo());
        }
        //1.2 时间检测
        if (activityEntity.getBeginDateTime().after(currentDate) || activityEntity.getEndDateTime().before(currentDate)) {
            throw new AppException(ResponseCode.ACTIVITY_DATE_ERROR.getCode(), ResponseCode.ACTIVITY_DATE_ERROR.getInfo());
        }
        //2.检查用户是否有没用的订单
        UserRaffleOrderEntity userRaffleOrderEntity = activityRepository.queryNoUsedRaffleOrder(partakeRaffleActivityEntity);
        if (userRaffleOrderEntity != null) {
            log.error("用户有未使用的订单：{}", userRaffleOrderEntity.getOrderId());
            return userRaffleOrderEntity;
       }

        // 3. 额度账户过滤&返回账户构建对象
        CreatePartakeOrderAggregate createPartakeOrderAggregate = this.doFilterAccount(userId, activityId, currentDate);

        //4.创建订单
        UserRaffleOrderEntity userRaffleOrder =this.buildUserRaffleOrder(userId, activityId, currentDate);

        // 5. 填充抽奖单实体对象
        createPartakeOrderAggregate.setUserRaffleOrderEntity(userRaffleOrder);

        // 6. 保存聚合对象 - 一个领域内的一个聚合是一个事务操作
        activityRepository.saveCreatePartakeOrderAggregate(createPartakeOrderAggregate);

        // 7. 返回订单信息
        return userRaffleOrder;


    }

    protected abstract UserRaffleOrderEntity buildUserRaffleOrder(String userId, Long activityId, Date currentDate);

    protected abstract CreatePartakeOrderAggregate doFilterAccount(String userId, Long activityId, Date currentDate);
}
