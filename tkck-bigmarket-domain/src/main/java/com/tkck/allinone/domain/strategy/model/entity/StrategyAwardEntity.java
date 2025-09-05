package com.tkck.allinone.domain.strategy.model.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class StrategyAwardEntity {
    /*策略id*/
    private Integer strategyId;
    /*奖品内部id*/
    private Integer awardId;
    /*概率*/
    private Double awardRate;
    /*奖品数量*/
    private Integer awardCount;
    /*奖品剩余数量*/
    private Integer awardCountSurplus;

}
