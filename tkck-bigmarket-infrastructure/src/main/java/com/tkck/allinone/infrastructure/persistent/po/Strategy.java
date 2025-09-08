package com.tkck.allinone.infrastructure.persistent.po;

import lombok.Data;

import java.util.Date;
@Data

public class Strategy {
    /**
     * 主键*/
    private Integer id;
    /**
     * 策略id*/
    private Integer strategyId;
    /**
     * 策略描述*/
    private String strategyDesc;
    /**
     * 创建时间*/
    private Date createTime;
    /**
     * 更新时间*/
    private Date updateTime;
    /**
     * 策略规则描述
     */
    private String ruleModels;
}
