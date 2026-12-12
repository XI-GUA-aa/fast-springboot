package com.fast.system.service;

import com.fast.system.domain.User;

/**
 * 用户service接口
 * 通过用户名查询用户
 */
public interface IUserService {
    public User selectUserByUserName(String userName);

    /**
     * 通过用户ID查询用户信息
     * @param userId
     * @return
     */
    User selectUserById(Long userId);

    boolean registerUser(User newUser);

    /**
     * 更新用户头像
     * @param userId
     * @param avatar
     * @return
     */
    int updateUserAvatar(long userId, String avatar);
}
