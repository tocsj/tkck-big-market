package com.tkck.allinone.domain.strategy.service.rule;

import com.tkck.allinone.domain.strategy.model.entity.RaffleAwardEntity;
import com.tkck.allinone.domain.strategy.model.entity.RaffleFactorEntity;
import com.tkck.allinone.domain.strategy.model.entity.RuleActionEntity;
import com.tkck.allinone.domain.strategy.model.entity.StrategyEntity;
import com.tkck.allinone.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import com.tkck.allinone.domain.strategy.model.vo.StrategyAwardRuleModelVO;
import com.tkck.allinone.domain.strategy.repository.IStrategyRepository;
import com.tkck.allinone.domain.strategy.service.IRaffleStrategy;
import com.tkck.allinone.domain.strategy.service.armory.IStrategyDispatch;
import com.tkck.allinone.domain.strategy.service.rule.chain.ILogicChain;
import com.tkck.allinone.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import com.tkck.allinone.types.enums.ResponseCode;
import com.tkck.allinone.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

/**
 * 抽奖策略抽象类，定义抽奖的标准流程
 */
@Slf4j
public abstract class AbstractRaffleStrategy implements IRaffleStrategy {
    // 策略仓储服务 -> domain层像一个大厨，仓储层提供米面粮油
    protected IStrategyRepository repository;
    // 策略调度服务 -> 只负责抽奖处理，通过新增接口的方式，隔离职责，不需要使用方关心或者调用抽奖的初始化
    protected IStrategyDispatch strategyDispatch;

    private DefaultChainFactory defaultChainFactory;

    public AbstractRaffleStrategy(IStrategyRepository repository, IStrategyDispatch strategyDispatch, DefaultChainFactory defaultChainFactory) {
        this.repository = repository;
        this.strategyDispatch = strategyDispatch;
        this.defaultChainFactory = defaultChainFactory;
    }

    @Override
    public RaffleAwardEntity performRaffle(RaffleFactorEntity raffleFactorEntity) {
        // 1. 参数校验
        String userId = raffleFactorEntity.getUserId();
        Long strategyId = raffleFactorEntity.getStrategyId();
        if (null == strategyId || StringUtils.isBlank(userId)) {
            throw new AppException(ResponseCode.ILLEGAL_PARAMETER.getCode(), ResponseCode.ILLEGAL_PARAMETER.getInfo());
        }
        //2. 查询策略
        StrategyEntity strategy = repository.queryStrategyEntityByStrategyId(strategyId);

        //3.从filter改为责任链模式
        ILogicChain iLogicChain = defaultChainFactory.openLogicChain(strategyId);
        Integer awardId = iLogicChain.logic(userId, strategyId);

        // 5. 查询奖品规则「抽奖中（拿到奖品ID时，过滤规则）、抽奖后（扣减完奖品库存后过滤，抽奖中拦截和无库存则走兜底）」
        StrategyAwardRuleModelVO strategyAwardRuleModelVO = repository.queryStrategyAwardRuleModelVO(strategyId, awardId);



        //6.抽奖中过滤
        RuleActionEntity<RuleActionEntity.RaffleCenterEntity> ruleActionCenterEntity = this.doCheckRaffleCenterLogic(RaffleFactorEntity.builder()
                .UserId(userId)
                .strategyId(strategyId)
                .awardId(awardId)
                .build(), strategyAwardRuleModelVO.raffleCenterRuleModelList());

        if (RuleLogicCheckTypeVO.TAKE_OVER.getCode().equals(ruleActionCenterEntity.getCode())){
            log.info("【临时日志】中奖中规则拦截，通过抽奖后规则 rule_luck_award 走兜底奖励。");
            return RaffleAwardEntity.builder()
                    .awardDesc("中奖中规则拦截，通过抽奖后规则 rule_luck_award 走兜底奖励。")
                    .build();
        }

        return RaffleAwardEntity.builder()
                .awardId(awardId)
                .build();
    }

    protected abstract RuleActionEntity<RuleActionEntity.RaffleCenterEntity> doCheckRaffleCenterLogic(RaffleFactorEntity build, String... logics) ;


    protected abstract RuleActionEntity<RuleActionEntity.RaffleBeforeEntity> doCheckRaffleBeforeLogic(RaffleFactorEntity raffleFactorEntity, String... logics);


}
