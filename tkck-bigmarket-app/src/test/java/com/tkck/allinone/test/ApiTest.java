package com.tkck.allinone.test;

import com.tkck.allinone.infrastructure.persistent.redis.IRedisService;
import com.tkck.allinone.infrastructure.persistent.redis.RedissonService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class ApiTest {
    @Resource
    private RedissonClient redissonClient;
    @Test
    public void test() throws ClassNotFoundException, InstantiationException, IllegalAccessException {
        RMap<Object, Object> map= redissonClient.getMap("strategy_id_10001");
        map.put("1","101");
        map.put("2","102");
        map.put("3","103");
        log.info("测试完成");
    }

}
