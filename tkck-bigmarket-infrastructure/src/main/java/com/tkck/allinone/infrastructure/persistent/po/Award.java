package com.tkck.allinone.infrastructure.persistent.po;

import lombok.Data;

import java.util.Date;

@Data
public class Award {
    /*主键*/
    private Integer id;
    /*奖品id*/
    private Integer awardId;
    /*奖品名称*/
    private String awardKey;
    /*奖品参数*/
    private String awardConfig;
    /*奖品描述*/
    private String awardDesc;
    /*创建时间*/
    private Date createTime;
    /*更新时间*/
    private Date updateTime;
}
