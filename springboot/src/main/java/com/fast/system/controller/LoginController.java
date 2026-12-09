package com.fast.system.controller;

import com.fast.system.configure.TokenService;
import com.fast.system.domain.AjaxResult;
import com.fast.system.domain.LoginBody;
import com.fast.system.domain.LoginUser;
import com.fast.system.domain.User;
import com.fast.system.service.IUserService;
import com.fast.system.utils.SecurityUtils;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * 登录验证控制器，负责处理用户登录请求。
 */
@RestController
public class LoginController extends BaseController {

    @Resource
    private IUserService userService;

    @Resource
    private TokenService tokenService;

    /**
     * 用户登录接口。
     *
     * @param loginBody 请求体中的用户名和密码
     * @return 登录结果；成功时返回 JWT token
     */
    @PostMapping("/login")
    public AjaxResult login(@RequestBody(required = false) LoginBody loginBody) {
        // 检查请求体、用户名和密码是否为空或仅包含空白字符。
        if (loginBody == null
                || loginBody.getUsername() == null
                || loginBody.getPassword() == null
                || loginBody.getUsername().isBlank()
                || loginBody.getPassword().isBlank()) {
            return AjaxResult.error("用户名或密码不能为空");
        }

        String username = loginBody.getUsername().trim();
        User user = userService.selectUserByUserName(username);

        // 使用相同提示，避免通过登录接口判断用户名是否存在。
        if (user == null || !loginBody.getPassword().equals(user.getPassword())) {
            return AjaxResult.error("用户名或密码错误");
        }

        LoginUser loginUser = new LoginUser(user.getUserId(), user);
        String token = tokenService.createToken(loginUser);

        AjaxResult result = AjaxResult.success();
        result.put("token", token);
        return result;
    }

    /**
     * 获取当前用户信息
     */
    @GetMapping("/getInfo")
    public AjaxResult getInfo() {
        //获取当前登录用户id
        Long userId = SecurityUtils.getUserId();
        //根据用户id获得用户信息
        User user = userService.selectUserById(userId);
        //
        return success(user);
    }
}
