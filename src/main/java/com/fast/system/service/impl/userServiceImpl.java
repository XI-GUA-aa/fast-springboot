package com.fast.system.service.impl;

import com.fast.system.domain.User;
import com.fast.system.mapper.UserMapper;
import com.fast.system.service.IUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * 用户 Service 实现类，负责实现用户相关的业务逻辑。
 */
@Service
public class userServiceImpl implements IUserService {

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
}
