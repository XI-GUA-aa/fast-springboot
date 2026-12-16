package com.fast.system.service;

import com.fast.system.domain.User;

import java.util.List;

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

    /**
     *查询用户列表
     * @param user 查询参数
     * @return 用户列表数据
     */
    List<User> selectUserList(User user);

    /**
     * 新增用户
     * @param user 表单数据
     * @return 是否新增成功
     */
    int insertUser(User user);

    /**
     * 删除用户
     * @param userIds 用户id数组
     * @return 是否删除成功
     */
    int deleteUserByUserIds(Long[] userIds);
}
