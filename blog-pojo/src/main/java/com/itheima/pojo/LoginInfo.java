package com.itheima.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 登录成功返回信息 (不回传密码)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginInfo {
    private Integer id;        // 用户 ID
    private String username;  // 用户名
    private String nickname;  // 昵称
    private String token;      // JWT 令牌
}
