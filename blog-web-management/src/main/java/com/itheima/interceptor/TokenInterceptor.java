package com.itheima.interceptor;

import com.itheima.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
//@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        //        1.获取请求路径
//        String requestURI = request.getRequestURI();
//
////        2.判断是不是登录请求 判断请求路径是不是/login
//        if(requestURI.contains("/login")){
//            log.info("登录请求，放行");
//            return true;
//        }

//        3.获取请求头token
        String token = request.getHeader("token");
//        4.判断token是否存在，不存在说明没登录，返回401
        if(token==null||token.isEmpty()){
            log.info("令牌为空，响应401");
            response.setStatus(401);
            return  false;
        }
//        5.存在，解析token，校验令牌，失败返回401
        try {
            JwtUtils.parseJWT(token);
        }catch (Exception e){
            log.info("令牌非法，响应401");
            response.setStatus(401);
            return false;

        }
//        6.校验成功：放行
        log.info("令牌合法，放行");
        return true;

    }
}
