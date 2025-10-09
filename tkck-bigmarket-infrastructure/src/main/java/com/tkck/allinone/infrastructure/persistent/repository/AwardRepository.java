package com.tkck.allinone.infrastructure.persistent.repository;

import cn.bugstack.middleware.db.router.strategy.IDBRouterStrategy;
import com.alibaba.fastjson.JSON;
import com.tkck.allinone.domain.award.model.aggregate.UserAwardRecordAggregate;
import com.tkck.allinone.domain.award.model.entity.TaskEntity;
import com.tkck.allinone.domain.award.model.entity.UserAwardRecordEntity;
import com.tkck.allinone.domain.award.repository.IAwardRepository;
import com.tkck.allinone.infrastructure.event.EventPublisher;
import com.tkck.allinone.infrastructure.persistent.dao.ITaskDao;
import com.tkck.allinone.infrastructure.persistent.dao.IUserAwardRecordDao;
import com.tkck.allinone.infrastructure.persistent.dao.IUserRaffleOrderDao;
import com.tkck.allinone.infrastructure.persistent.po.Task;
import com.tkck.allinone.infrastructure.persistent.po.UserAwardRecord;
import com.tkck.allinone.infrastructure.persistent.po.UserRaffleOrder;
import com.tkck.allinone.types.enums.ResponseCode;
import com.tkck.allinone.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;


import javax.annotation.Resource;

@Component
@Slf4j
public class AwardRepository implements IAwardRepository {
    @Resource
    private IDBRouterStrategy dbRouter;
    @Resource
    private TransactionTemplate transactionTemplate;
    @Resource
    private ITaskDao taskDao;
    @Resource
    private IUserAwardRecordDao userAwardRecordDao;
    @Resource
    private EventPublisher eventPublisher;
    @Resource
    private IUserRaffleOrderDao userRaffleOrderDao;

    @Override
    public void saveUserAwardRecord(UserAwardRecordAggregate userAwardRecordAggregate) {
        UserAwardRecordEntity userAwardRecordEntity = userAwardRecordAggregate.getUserAwardRecordEntity();
        TaskEntity taskEntity = userAwardRecordAggregate.getTaskEntity();
        String userId = userAwardRecordEntity.getUserId();
        Long activityId = userAwardRecordEntity.getActivityId();
        Integer awardId = userAwardRecordEntity.getAwardId();
        //构建useraward
        UserAwardRecord userAwardRecord =UserAwardRecord.builder()
                .userId(userId)
                .activityId(activityId)
                .strategyId(userAwardRecordEntity.getStrategyId())
                .orderId(userAwardRecordEntity.getOrderId())
                .awardId(awardId)
                .awardTitle(userAwardRecordEntity.getAwardTitle())
                .awardTime(userAwardRecordEntity.getAwardTime())
                .awardState(userAwardRecordEntity.getAwardState().getCode())
                .awardTime(userAwardRecordEntity.getAwardTime())
                .build();


        //构建task
        Task task = new Task();
        task.setUserId(userId);
        task.setState(taskEntity.getState().getCode());
        task.setTopic(taskEntity.getTopic());
        task.setMessage(JSON.toJSONString(taskEntity.getMessage()));
        task.setMessageId(taskEntity.getMessageId());

        UserRaffleOrder userRaffleOrderReq = new UserRaffleOrder();
        userRaffleOrderReq.setUserId(userAwardRecordEntity.getUserId());
        userRaffleOrderReq.setOrderId(userAwardRecordEntity.getOrderId());

        try {
            dbRouter.doRouter(userId);
            transactionTemplate.execute(status->{
                try{
                    // 写入记录
                    userAwardRecordDao.insert(userAwardRecord);
                    // 写入任务
                    taskDao.insert(task);
                    //消费抽奖单
                    int count = userRaffleOrderDao.updateUserRaffleOrderStateUsed(userRaffleOrderReq);
                    if (1 != count) {
                        status.setRollbackOnly();
                        log.error("写入中奖记录，用户抽奖单已使用过，不可重复抽奖 userId: {} activityId: {} awardId: {}", userId, activityId, awardId);
                        throw new AppException(ResponseCode.ACTIVITY_ORDER_ERROR.getCode(), ResponseCode.ACTIVITY_ORDER_ERROR.getInfo());
                    }
                    return 1;
                }catch (DuplicateKeyException e){
                    status.setRollbackOnly();
                    log.error("写入中奖记录，唯一索引冲突 userId: {} activityId: {} awardId: {}", userId, activityId, awardId, e);
                    throw new AppException(ResponseCode.INDEX_DUP.getCode(), e);
                }
            });


        }finally {
            dbRouter.clear();
        }

        //发送MQ
        try{
            // 发送消息【在事务外执行，如果失败还有任务补偿】
            eventPublisher.publish(task.getTopic(), task.getTopic());
            // 更新数据库记录，task 任务表
            taskDao.updateTaskSendMessageCompleted(task);
        }catch (Exception e){
            log.error("发送MQ消息失败 topic:{} message:{}", task.getTopic(), task.getMessage(), e);
            taskDao.updateTaskSendMessageFailed(task);

        }




    }
}
