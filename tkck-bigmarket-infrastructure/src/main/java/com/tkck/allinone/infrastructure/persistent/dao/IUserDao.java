package com.tkck.allinone.infrastructure.persistent.dao;

import com.tkck.allinone.infrastructure.persistent.po.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface IUserDao {

    User queryUserById(String userId);
}
