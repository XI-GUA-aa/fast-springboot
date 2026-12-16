package com.fast.system.service.impl;

import com.fast.system.domain.User;
import com.fast.system.mapper.UserMapper;
import com.fast.system.service.IUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户 Service 实现类，负责实现用户相关的业务逻辑。
 */
@Service
public class UserServiceImpl implements IUserService {

    /** 注入 MyBatis 用户 Mapper，用于访问用户数据。 */
    @Resource
    private UserMapper userMapper;

    /**
     * 根据用户名查询用户。
     *
     * @param userName 用户名
     * @return 匹配的用户；没有匹配记录时返回 null
     */
    @Override
    public User selectUserByUserName(String userName) {
        return userMapper.selectUserByUserName(userName);
    }

    @Override
    public User selectUserById(Long userId) {
        return userMapper.selectUserById(userId);
    }

    /**
     * 注册用户
     * @param newUser
     * @return
     */
    @Override
    public boolean registerUser(User newUser) {
        //根据用户名查询用户信息
        User user = userMapper.selectUserByUserName(newUser.getUserName());
        if (user != null) {
            throw new RuntimeException("用户名已存在，请更换用户名之后再注册");
        }
        return userMapper.insertUser(newUser) > 0;

     //   return userMapper.insertUser(newUser) > 0;
    }

    @Override
    public int updateUserAvatar(long userId, String avatar) {
        return userMapper.updateUserAvatar(userId, avatar);
    }

    @Override
    public int updateUser(User user) {
        return userMapper.updateUser(user);
    }

    @Override
    public int resetPwd(Long userId, String newPwd) {
        return userMapper.resetPwd(userId, newPwd);
    }

    @Override
    public List<User> selectUserList(User user) {
        return userMapper.selectUserList(user);
    }

    /**
     * 新增用户
     * @param user 表单数据
     * @return
     */
    @Override
    public int insertUser(User user) {
        return userMapper.insertUser(user);
    }

    @Override
    public int deleteUserByUserIds(Long[] userIds) {
        return userMapper.deleteUserByUserIds(userIds);
    }
}
