package com.itheima.pojo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 博主账户 (单用户, 即作者本人)
 */
@Data
public class User {
    private Integer id;          // ID, 主键
    private String username;     // 登录用户名
    private String password;     // 密码
    private String nickname;     // 昵称
    private String avatar;       // 头像 URL
    private String bio;          // 个人简介
    private String skills;       // 爱好/擅长(逗号分隔标签)
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
}
