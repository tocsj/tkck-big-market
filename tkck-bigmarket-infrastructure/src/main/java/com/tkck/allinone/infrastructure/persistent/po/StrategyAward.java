package com.tkck.allinone.infrastructure.persistent.po;


import lombok.Data;

import java.util.Date;

@Data
public class StrategyAward {
    /*主键*/
    private Integer id;
    /*策略id*/
    private Integer strategyId;
    /**/
    private Integer awardId;
    /*奖品id*/
    private String awardTitle;
    /*奖品标题*/
    private String awardSubtitle;
    /*奖品副标题*/
    private Date createTime;
    /*创建时间*/
    private Date updateTime;
    /*更新时间*/
    private Double awardRate;
    /*概率*/
    private Integer sort;
    /*排序*/
    private Integer awardCount;
    /*奖品数量*/
    private Integer awardCountSurplus;

    private String ruleModels;
}