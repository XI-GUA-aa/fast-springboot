package com.fast.system.controller;

import com.fast.system.domain.AjaxResult;
import com.fast.system.domain.User;
import com.fast.system.service.IUserService;
import com.fast.system.utils.SecurityUtils;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController // 标记这个类是一个REST API控制器（它会自动把返回值转化为json格式）
@RequestMapping("/")
public class IndexController extends BaseController {
    @Resource
    private IUserService userService;
    @GetMapping
    public AjaxResult home(){

        return AjaxResult.success("后端启动成功");
    }
    /*
    测试接口
     */
    @GetMapping("/selectUserByUserName/{userName}")
    public AjaxResult test(@PathVariable String userName){

        User user = userService.selectUserByUserName(userName);
        if(user == null){
            return AjaxResult.error("用户名为"+userName + "的用户不存在");
        }
        return success(user);
    }

    @GetMapping("/text")
    public AjaxResult text(){

        return success(SecurityUtils.getUserId());
    }

}
