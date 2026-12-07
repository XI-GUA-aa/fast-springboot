package com.fast.system.service;

import com.fast.system.domain.User;

/**
 * 用户service接口
 * 通过用户名查询用户
 */
public interface IUserService {
    public User selectUserByUserName(String userName);
}
