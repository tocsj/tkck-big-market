package com.tkck.allinone.infrastructure.persistent.po;

import lombok.Data;

import java.util.Date;

@Data
public class User {
    private String userName;
    private String password;
    private Date createTime;
    private Date updateTime;
}
