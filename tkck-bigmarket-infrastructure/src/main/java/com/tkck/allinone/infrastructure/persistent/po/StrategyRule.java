package com.tkck.allinone.infrastructure.persistent.po;


import lombok.Data;

import java.util.Date;
@Data

public class StrategyRule {
     /*主键*/
     private Integer id;
     /*策略id*/
     private Integer strategyId;
     /*奖品id*/
     private Integer awardId;
     /*规则类型【1-策略规则、2-奖品规则】*/
     private Integer ruleType;
     /*规则类型【rule_lock】*/
     private String ruleModel;
     /*规则比值*/
     private Integer ruleValue;
     /*规则描述*/
     private String ruleDesc;
     /*创建时间*/
     private Date createTime;
     /*更新时间*/
     private Date updateTime;
}
