package com.fast.system.mapper;

import com.fast.system.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户Mapper
 * 作用是 1.告诉mybatis这是一个Mapper接口 2.mybatis会自动为这个接口生成代理实现类 3.SpringBoor启动时候会自动扫描@Mapper注释的接口，并注册成为bean
 */
@Mapper
public interface UserMapper {
    /**
     * 根据用户名查询用户
     */
    public User selectUserByUserName(@Param("userName") String userName);

    User selectUserById(Long userId);

    /**
     * 新增用户 return的是是否成功
     * @param user
     * @return
     */
    int insertUser(User user);

    /**
     * 更新用户头像
     * @param userId
     * @param avatar
     * @return
     */
    int updateUserAvatar(@Param("userId") long userId, @Param("avatar") String avatar);

    int updateUser(User user);

    /**
     * 重置密码
     * @param userId 用户ID
     * @param newPwd 要修改成的密码
     * @return 是否成功
     */
    int resetPwd(@Param("userId") Long userId, @Param("newPwd") String newPwd);

    /**
     * 查询用户数据
     * @param user
     * @return
     */
    List<User> selectUserList(User user);

    /**
     * 删除用户
     * @param userIds
     * @return
     */
    int deleteUserByUserIds(@Param("userIds") Long[] userIds);
}
