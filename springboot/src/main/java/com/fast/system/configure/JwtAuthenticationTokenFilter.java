package com.fast.system.configure;

import com.fast.system.domain.LoginUser;
import jakarta.annotation.Resource;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * JWT认证令牌过滤器
 * 拦截所有http请求 从请求头中提取JWT token 验证并且设置用户认证信息
 * 安检员
 */
@Component
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {
    @Resource
    private TokenService tokenService;
    /**
     * 过滤器的核心方法
     * 作用 从请求头中提取token  验证用户信息 设置security认证信息
     * @param request
     * @param response
     * @param chain
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
        //从HTTP请求中解析用户信息
       LoginUser loginUser = tokenService.getLoginUser(request);
       //判断是否需要设置认证信息
        if (loginUser != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            try{
                //验证token是否过期
                tokenService.verifyToken(loginUser);
                //构建认证令牌
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginUser,null,loginUser.getAuthorities());
                //设置认证详情
                authenticationToken.setDetails(new WebAuthenticationDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }catch(Exception e){
                //处理验证失败的情况
                SecurityContextHolder.clearContext();

            }


        }
        //继续执行后续的过滤器 无论是否执行成功
        chain.doFilter(request, response);
    }
}
