package com.fast.system.config;

import com.fast.system.configure.JwtAuthenticationEntryPoint;
import com.fast.system.configure.JwtAuthenticationTokenFilter;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security 配置类。
 */
@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {

    @Resource
    private JwtAuthenticationEntryPoint authenticationEntryPoint;
    @Resource
    private JwtAuthenticationTokenFilter authenticationTokenFilter;
    /**
     * 配置 Spring Security 过滤器链。
     */
    @Bean
    protected SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 使用项目中的跨域配置
                .cors(Customizer.withDefaults())

                // 前后端分离并使用 JWT 时关闭 CSRF 防护
                .csrf(AbstractHttpConfigurer::disable)

                // 允许同源页面使用 iframe 加载本站内容
                .headers(headers ->
                        headers.frameOptions(frame -> frame.sameOrigin()))

                // 使用无状态认证，不创建 HTTP Session
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 配置认证失败时的处理方式
                .exceptionHandling(exception ->
                        exception.authenticationEntryPoint(authenticationEntryPoint))

                // 配置接口访问权限
                .authorizeHttpRequests(request -> request
                        .requestMatchers("/login", "/register","/profile/**").permitAll()
                        .anyRequest().authenticated())

                // 配置退出登录接口
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessHandler((request, response, authentication) ->
                                response.setStatus(HttpServletResponse.SC_OK)))
                //添加jwt的过滤器，在用户密码过滤器之前执行
                // 8. 添加 JWT 过滤器，在用户名密码认证过滤器之前执行
                 .addFilterBefore(
                         authenticationTokenFilter,
                         UsernamePasswordAuthenticationFilter.class
        );
        return http.build();
    }
}
