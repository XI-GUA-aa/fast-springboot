package com.fast.system.configure;

import com.fast.system.domain.AjaxResult;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * jwt认证入口点处理类
 * 作用 当用户访问受保护接口但是未认证的时候，统一返回json格式的错误信息
 * 相当于系统的门卫
 */
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
    @Resource
    private ObjectMapper objectMapper;
    /**
     * 认证入口点方法
     * 当用户访问需要认证的接口但是没有认证的时候，我们的Security会自动调用这个方法
     * @param request
     * @param response
     * @param e
     * @throws IOException
     * @throws ServletException
     */
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException e) throws IOException, ServletException {
        //先设置http状态码为401
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        //设置响应内容为json
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        //设置字符编码为UTF-8避免中文乱码
        response.setCharacterEncoding("UTF-8");
        //构建统一的错误响应
        String jsonResponse = objectMapper.writeValueAsString(AjaxResult.error(401,"登录已经过期请重新登录"));
        //将json响应数据写入HTTP响应体
        response.getWriter().write(jsonResponse);
    }
}
