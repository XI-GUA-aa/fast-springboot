package com.fast.system.config;

import java.util.TimeZone;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 项目基础配置类。
 */
@Configuration
@MapperScan("com.fast.**.mapper")
public class ApplicationConfig {

    /**
     * 配置 Jackson 处理 JSON 日期时使用的时区。
     */
    @Bean
    public JsonMapperBuilderCustomizer jsonMapperBuilderCustomizer() {
        return jsonMapperBuilder -> jsonMapperBuilder.defaultTimeZone(
                TimeZone.getTimeZone("Asia/Shanghai")
        );
    }
}
