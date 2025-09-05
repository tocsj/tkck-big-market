package com.tkck.allinone.test.domain;

import com.tkck.allinone.domain.strategy.service.armory.IStrategyArmory;
import com.tkck.allinone.domain.strategy.service.armory.StrategyArmory;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@RunWith(SpringRunner.class)
@SpringBootTest
@Slf4j
public class StrategyArmoryTest {
    @Resource
    private IStrategyArmory strategyArmory;
    @Test
    public void test() {
        strategyArmory.assembleLotteryStrategy(10001L);

        log.info("test");
    }
    @Test
    public void test_getAssembleRandomval(){
        log.info("测试结果1：{}-测试奖品id",strategyArmory.getRandomAwardId(10001L));
        log.info("测试结果2：{}-测试奖品id",strategyArmory.getRandomAwardId(10001L));
        log.info("测试结果3：{}-测试奖品id",strategyArmory.getRandomAwardId(10001L));
    }

}
