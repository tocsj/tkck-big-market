package com.tkck.allinone.domain.strategy.service.rule.tree.impl;

import com.tkck.allinone.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.tkck.allinone.domain.strategy.model.vo.StrategyAwardStockKeyVO;
import com.tkck.allinone.domain.strategy.repository.IStrategyRepository;
import com.tkck.allinone.domain.strategy.service.armory.IStrategyDispatch;
import com.tkck.allinone.domain.strategy.service.rule.tree.ILogicTreeNode;
import com.tkck.allinone.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;

/**
 * 库存处理节点
 */
@Slf4j
@Component("rule_stock")
public class RuleStockLogicTreeNode implements ILogicTreeNode {
    @Resource
    private IStrategyRepository repository;
    @Resource
    private IStrategyDispatch strategyDispatch;

    @Override
    public DefaultTreeFactory.TreeActionEntity logic(String userId, Long strategyId, Integer awardId,String ruleValue, Date endTime) {
        //库存操作
        Boolean status = strategyDispatch.subtractionAwardStock(strategyId, awardId,endTime);
        //减库存成功
        if(status){
            // 写入延迟队列，延迟消费更新数据库记录。【在trigger的job；UpdateAwardStockJob 下消费队列，更新数据库记录】

            log.info("规则过滤-库存扣减-成功 userId:{} strategyId:{} awardId:{}", userId, strategyId, awardId);

            repository.awardStockConsumeSendQueue(StrategyAwardStockKeyVO.builder()
                    .strategyId(strategyId)
                    .awardId(awardId)
                    .build());
        }

        return DefaultTreeFactory.TreeActionEntity.builder()
                .ruleLogicCheckTypeVO(RuleLogicCheckTypeVO.TAKE_OVER)
                .strategyAwardVO(DefaultTreeFactory.StrategyAwardVO.builder()
                        .awardId(awardId)
                        .awardRuleValue(ruleValue)
                        .build())
                .build();
    }
}
