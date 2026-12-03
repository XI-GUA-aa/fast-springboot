package com.fast.system.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * 程序基础配置类
 *
 * 这个类是springboot应用程序的基础配置中心
 * 负责配置一些通用的全局的程序设置
 * 比如时区设置
 */
@Configuration //告诉配置类我是配置类，告诉配置类需要配置这个
@MapperScan("com.fast.**.mapper") //告诉mybatis去哪里找数据库接口
public class ApplicationConfig {
    /**
     * 时区配置
     */
}
