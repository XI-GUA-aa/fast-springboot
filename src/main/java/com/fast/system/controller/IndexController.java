package com.fast.system.controller;

import com.fast.system.domain.AjaxResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController // 标记这个类是一个REST API控制器（它会自动把返回值转化为json格式）
@RequestMapping("/")
public class IndexController extends BaseController {

    @GetMapping
    public AjaxResult home(){

        return AjaxResult.success("后端启动成功");
    }
    /*
    测试接口
     */
    @GetMapping("/test")
    public AjaxResult test(){
        return success();
    }
}
