package com.fast.system.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * 登录用户身份类
 * 封装登录用户的信息
 * 相当于系统内部的用户身份证
 */
@Data
@NoArgsConstructor
public class LoginUser implements UserDetails {
    //用户id唯一标识
    private long userId;
    //用户登录的时间戳
    private Long loginTime;
    //国企时间
    private Long expireTime;

    //用户信息 关联User实体信息
    private User user;
    //带参数的构造方法
    public LoginUser(Long userId,User user) {
        this.userId = userId;
        this.user = user;
    }
    /**
     * 获取用户的权限集合
     * @return
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    /**
     * 获取用户的密码
     * @return
     */
    @Override
    public @Nullable String getPassword() {
        return user.getPassword();
    }

    /**
     * 获取用户的用户名
     * @return
     */
    @Override
    public String getUsername() {
        return user.getUserName();
    }
}
