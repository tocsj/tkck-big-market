package com.tkck.allinone.test;

import com.tkck.allinone.infrastructure.persistent.dao.IUserCreditAccountDao;
import com.tkck.allinone.infrastructure.persistent.po.UserCreditAccount;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class myTest {
    @Resource
    private IUserCreditAccountDao userCreditAccountDao;
    @Test
    public void test() {
        UserCreditAccount userCreditAccount = userCreditAccountDao.selectByUserId(1L);
        System.out.println(userCreditAccount);
    }
}
