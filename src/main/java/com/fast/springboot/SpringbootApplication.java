package com.fast.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
//排除数据源的自动配置，我们要自定义数据源的配置
@SpringBootApplication(
        scanBasePackages = "com.fast",
        exclude = { DataSourceAutoConfiguration.class }
)
public class SpringbootApplication {
    //main方法：整个java程序的入口点
    //启动springboot应用
    public static void main(String[] args) {
        SpringApplication.run(SpringbootApplication.class, args);
    }

}
