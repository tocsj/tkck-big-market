package com.tkck.allinone.test.infrastructure;

import com.tkck.allinone.domain.strategy.model.vo.RuleTreeVO;
import com.tkck.allinone.domain.strategy.repository.IStrategyRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class StrategyRepositoryTest {
    @Resource
    private IStrategyRepository repository;

    @Test
    public void queryRuleTreeVOByTreeId(){

        RuleTreeVO ruleTreeVO = repository.queryRuleTreeVOByTreeId("tree_lock");
        log.info("ruleTreeVO:{}",ruleTreeVO);
    }


}
