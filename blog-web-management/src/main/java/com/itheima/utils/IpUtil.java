package com.itheima.utils;

import jakarta.servlet.http.HttpServletRequest;

/**
 * 获取客户端真实 IP（处理反向代理场景）
 */
public class IpUtil {

    public static String getClientIp(HttpServletRequest request) {
        String[] headers = {
                "X-Forwarded-For",
                "X-Real-IP",
                "Proxy-Client-IP",
                "WL-Proxy-Client-IP",
                "HTTP_CLIENT_IP",
                "HTTP_X_FORWARDED_FOR"
        };
        for (String header : headers) {
            String ip = request.getHeader(header);
            if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
                int comma = ip.indexOf(',');
                if (comma > 0) {
                    ip = ip.substring(0, comma).trim();
                }
                return ip;
            }
        }
        return request.getRemoteAddr();
    }
}
