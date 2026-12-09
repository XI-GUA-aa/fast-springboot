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

        //在控制台打印成功启动信息
        System.out.println("╔══════════════════════════════════════╗\n" +
                "║                                      ║\n" +
                "║   ✅  后端启动成功！                  ║\n" +
                "║                                      ║\n" +
                "║   服务地址：http://localhost:8080     ║\n" +
                "║   登录接口：POST /login              ║\n" +
                "║                                      ║\n" +
                "╚══════════════════════════════════════╝");
    }

}
