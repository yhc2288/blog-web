package com.itheima.controller;

import com.itheima.pojo.User;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.Result;
import com.itheima.service.ArticleService;
import com.itheima.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Tag(name = "认证", description = "登录相关接口")
public class LoginController {

    @Autowired
    private UserService userService;

    @Operation(summary = "用户登录", description = "验证用户名密码，成功返回 JWT token 和用户信息")
    @PostMapping("/login")
    public Result Login(@RequestBody  User user){
        log.info("用户登录：{}",user);
        LoginInfo loginInfo = userService.login(user);
        if(loginInfo!=null)
            return Result.success(loginInfo);
        else
            return Result.error("用户名或密码错误");


    }
}
