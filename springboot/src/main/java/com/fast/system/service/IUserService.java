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

    /**
     * 修改用户信息
     * @param user 用户信息
     * @return 是否修改成功
     */
    int updateUser(User user);

    /**
     * 重置密码
     * @param userId 用户ID
     * @param newPwd 要修改成的密码
     * @return 是否成功
     */
    int resetPwd(Long userId, String newPwd);
}
