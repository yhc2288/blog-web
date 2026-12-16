package com.itheima.filter;

import jakarta.servlet.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

//@WebFilter(urlPatterns = "/*")/*拦截所有请求*/
@Slf4j
public class DemoFilter implements Filter {
//  过滤器初始化，web启动时执行，只执行一句（资源准备工作，需要才实现）
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("init初始化方法...");
    }
//  拦截到请求之后执行，执行很多次
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain) throws IOException, ServletException {
        log.info("拦截到了请求...");
//        拦截了之后需要放行
        filterChain.doFilter(request,response);
        log.info("拦截到请求-放行后...");
    }
//  销毁方法；web关闭时执行，只执行一次（资源释放工作，需要才释放）
    @Override
    public void destroy() {
        log.info("distory销毁方法...");
    }
}
