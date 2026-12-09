package com.fast.system.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.jspecify.annotations.NonNull;

/**
 * Spring MVC 资源和跨域配置。
 * <p>
 * 将上传文件映射为可访问的静态资源，并配置浏览器跨域访问规则。
 */
@Configuration
public class ResourceConfig implements WebMvcConfigurer {

    /**
     * 将 /profile/** 请求映射到 fast.profile 指定的本地文件目录。
     * 例如，fast.profile=./file 时，请求 /profile/a.png 会读取项目运行目录下的
     * file/a.png。
     *
     * @param registry Spring MVC 静态资源注册器
     */
    @Override
    public void addResourceHandlers(@NonNull ResourceHandlerRegistry registry) {
        String profilePath = fastConfig.getProfile();
        if (profilePath == null || profilePath.isBlank()) {
            return;
        }

        // file: 表示从服务器本地文件系统读取；末尾的 / 表示目录路径。
        registry.addResourceHandler("/profile/**")
                .addResourceLocations("file:" + profilePath + "/");
    }

    /**
     * 配置 Spring MVC 接口的全局跨域规则。
     * 当前允许任意来源、请求头和 HTTP 方法，适合本地开发调试。
     *
     * @param registry Spring MVC 跨域规则注册器
     */
    @Override
    public void addCorsMappings(@NonNull CorsRegistry registry) {
        registry.addMapping("/**")
                // 使用 patterns 才能与 allowCredentials(true) 一起允许来源匹配。
                .allowedOriginPatterns("*")
                .allowedHeaders("*")
                .allowedMethods("*")
                .allowCredentials(true)
                // 浏览器缓存预检请求结果 1800 秒。
                .maxAge(1800);
    }
}
