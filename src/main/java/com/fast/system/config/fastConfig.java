package com.fast.system.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

/**
 * 读取项目相关配置
 * 这个二类是一个“配置读取器” 专门负责读取application.yml
 * 可以看作是系统的项目配置管
 */
@Component //告诉spring 我是一个塑件 把我放到容器里面管理
@ConfigurationProperties(prefix = "fast") //核心注释：告诉spring：请读取项目配置文件中以fast开头的配置项
public class fastConfig {
    /**
     * 文件上传路径配置
     * 使用静态变量 可以通过类名直接访问 fastConfig.profile
     */
    private  static  String profile; //存储上传文件的基本路径


    public static String getProfile() {
        return profile;
    }

    /**
     * 设置上传路径
     *
     * spring会自动调用这个方法，把配置文件中的值传进来
     *
     * spring启动时候，先睹物配置文件，找到这个路径./file 创建fastConfig对象 调用setProfile()
     * @param profile 从配置文件中读物的上传路径
     */
    public void setProfile(String profile) {
        //把配置值设置到静态变量中
        fastConfig.profile = profile;
    }
}
