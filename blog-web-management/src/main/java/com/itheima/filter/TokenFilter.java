package com.itheima.filter;

import com.itheima.utils.CurrentHolder;
import com.itheima.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 1.获取请求路径与请求方式
        String requestURI = req.getRequestURI();
        String method = req.getMethod();

        // 2.放行登录接口
        if (requestURI.equals("/login")) {
            log.info("登录请求，放行");
            chain.doFilter(request, response);
            return;
        }

        // 2.1 放行 Knife4j / OpenAPI 接口文档路径
        boolean isDoc = requestURI.startsWith("/v3/api-docs")
                || requestURI.startsWith("/swagger-ui")
                || requestURI.startsWith("/swagger-resources")
                || requestURI.startsWith("/webjars")
                || requestURI.equals("/doc.html")
                || requestURI.equals("/favicon.ico");
        if (isDoc) {
            chain.doFilter(request, response);
            return;
        }

        // 3.放行游客端公开 GET 接口（文章/分类/标签/评论/合集/音乐的浏览查询）+ 点赞接口（POST /articles/{id}/like）
        boolean publicGet = "GET".equals(method) && (
                requestURI.startsWith("/articles") ||
                requestURI.startsWith("/categories") ||
                requestURI.startsWith("/tags") ||
                requestURI.startsWith("/series") ||
                requestURI.startsWith("/music") ||
                requestURI.startsWith("/comments"));
        // POST 点赞接口放行：/articles/{id}/like
        boolean publicLikePost = "POST".equals(method) && requestURI.matches("^/articles/\\d+/like$");
        if (publicGet || publicLikePost) {
            log.info("游客端公开接口，放行：{}", requestURI);
            chain.doFilter(request, response);
            return;
        }

        // 4.获取请求头 token
        String token = req.getHeader("token");
        // 5.token 不存在，返回 401
        if (token == null || token.isEmpty()) {
            log.info("令牌为空，响应401");
            resp.setStatus(401);
            return;
        }

        // 6.解析校验令牌，失败返回 401
        try {
            Claims claims = JwtUtils.parseJWT(token);
            Integer userId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(userId);
            log.info("当前登录用户 ID：{}，将其存入 ThreadLocal", userId);
        } catch (Exception e) {
            log.info("令牌非法，响应401");
            resp.setStatus(401);
            return;
        }

        // 7.校验成功：放行，访问结束后清理 ThreadLocal
        log.info("令牌合法，放行");
        try{
            chain.doFilter(request, response);

        }finally {
            CurrentHolder.remove();
        }

    }
}
