package com.tkck.allinone.domain.activity.service;


import com.tkck.allinone.domain.activity.repository.IActivityRepository;
import org.springframework.stereotype.Service;

/**
 *
 * @description 抽奖活动服务
 * @create 2024-03-16 08:41
 */
@Service
public class RaffleActivityService extends AbstractRaffleActivity {

    public RaffleActivityService(IActivityRepository activityRepository) {
        super(activityRepository);
    }

}
