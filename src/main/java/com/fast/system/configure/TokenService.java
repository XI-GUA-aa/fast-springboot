package com.fast.system.configure;

import com.fast.system.domain.LoginUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.filters.ExpiresFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import tools.jackson.databind.ObjectMapper;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/**
 * token 验证处理
 * 作用：Jwt令牌的生成、解析、验证
 * 相当于系统的身份证制作和检查站
 */
@Component
@Slf4j
public class TokenService {
    //令牌自定义标识 http请求头携带的token字段名
    @Value("${token.header}")
    private String header;
    //令牌密钥 用于加密和解密token的字符串
    @Value("${token.secret}")
    private String secret;
    @Value("${token.expireTime}")
    private int expireTime;

    //Jwt的签名密钥，将字符串secret转化成key对象
    private Key secretKey;

    //Json处理器，用于对象与JSON字符串的相互转化
    @Resource
    private ObjectMapper objectMapper;

    /**
     * 系统初始化时侯初始化密钥
     */
    @PostConstruct//在Bean创建完成之后，依赖注入完成后执行
    public void init(){
        //将配置的令牌密钥字符串转化为JWT的可用的key对象
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 创建令牌/制作身份证
     * 根据用户信息生成JWT token 使用场景 用户登录成功之后调用
     */
    public String createToken(LoginUser loginUser){
        //获取当前时间的时间戳
        long now = System.currentTimeMillis();
        //计算过期时间，把分钟转化为毫秒
        long expirationTime = now + TimeUnit.MINUTES.toMillis(expireTime);

        //更新用户信息中的时间字段
        loginUser.setExpireTime(expirationTime);
        loginUser.setLiginTime(now);

        //准备JWT的声明数据
        HashMap<String, Object> claims = new HashMap<>();
        //将loginUser对象转化为Json字符串
        try{
            claims.put("user_key", objectMapper.writeValueAsString(loginUser));
        }catch (Exception e){
            throw new RuntimeException("序列化用户信息失败");
        }
        //构建jwt token
        return Jwts.builder().setClaims(claims).setExpiration(new Date(expirationTime)).signWith(secretKey).compact();


    }

    /**
     * 获取用户身份信息
     *  功能：从http请求中提取token，解析出用户信息
     *  使用场景 拦截其中调用，验证用户是否登录
     */
    public LoginUser getLoginUser(HttpServletRequest request){
        //从请求头中获取token字符串
        String token = getToken(request);
        if(!StringUtils.hasText(token)){
            return null;
        }
        try{
            //解析token获得声明数据
            Claims claims = parseToken(token);
            //从声明数据中获取存储的用户json字符串
            String  userJson = claims.get("user_key", String.class);
            //将字符串反序列化
            return objectMapper.readValue(userJson, LoginUser.class);

        } catch (Exception e) {
            log.info("解析用户信息异常=>{}",String.valueOf(e));
        }
        return null;//解析失败
    }
    /**
     * 从https中提取token
     */
    public String getToken(HttpServletRequest request){
        String token = request.getHeader(header);
        if(StringUtils.hasText(token) && token.startsWith("Bearer ")){
            token = token.substring(7);
        }
        return token;
    }
    /**
     * 解析字符串获取token
     *
     */
    public Claims parseToken(String token){
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    /**
     * 验证令牌有效期
     */
    public void verifyToken(LoginUser loginUser){
        long expireTime = loginUser.getExpireTime();
        long currentTime = System.currentTimeMillis();
        if(expireTime - currentTime <= 0){
            throw new RuntimeException("token过期");
        }
    }}





