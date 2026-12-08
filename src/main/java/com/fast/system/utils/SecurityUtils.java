package com.fast.system.utils;

import com.fast.system.domain.LoginUser;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * 安全服务工具类
 */
public class SecurityUtils {
    /**
     * 获取当前登录对象
     * 功能：从security的上下文里面拿到当前已经认证的用户信息
     * @return
     */
    public static LoginUser getLoginUser() {

        return (LoginUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
    /**
     * 获取当前用户id的快速方法
     * 功能：快速获取当前登录用户的id
     */
    public static Long getUserId(){
        //调用getLoginUser()获取用户对象，然后返回其中的用户id
        return getLoginUser().getUserId();
    }

}
