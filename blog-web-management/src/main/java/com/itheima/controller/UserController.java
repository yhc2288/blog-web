package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.Result;
import com.itheima.pojo.User;
import com.itheima.service.UserService;
import com.itheima.utils.CurrentHolder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/user")
@Tag(name = "用户", description = "个人资料管理（需登录）")
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 获取当前登录用户的资料（昵称、头像、简介、爱好/擅长）
     */
    @Operation(summary = "获取当前用户资料", description = "返回当前登录用户的昵称、头像、简介、爱好/擅长等信息，不返回密码")
    @GetMapping("/profile")
    public Result profile() {
        Integer userId = CurrentHolder.getCurrentId();
        log.info("获取用户资料：{}", userId);
        User user = userService.getProfile(userId);
        return Result.success(user);
    }

    /**
     * 修改当前登录用户的资料
     */
    @Log
    @Operation(summary = "修改当前用户资料", description = "可修改昵称、头像 URL、简介、爱好/擅长；头像请先调用上传接口拿到 URL 再传")
    @PutMapping("/profile")
    public Result updateProfile(@RequestBody User user) {
        Integer userId = CurrentHolder.getCurrentId();
        user.setId(userId);
        log.info("修改用户资料：{}", userId);
        userService.updateProfile(user);
        return Result.success();
    }
}
