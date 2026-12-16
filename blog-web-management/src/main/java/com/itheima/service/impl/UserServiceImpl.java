package com.itheima.service.impl;

import com.itheima.mapper.UserMapper;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.User;
import com.itheima.service.UserService;
import com.itheima.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public LoginInfo login(User user) {
//        1.查询用户
        User e = userMapper.getByUsernameAndPassword(user);
//        2.用户存在返回对象
        if(e!=null) {
            log.info("用户登录成功：{}", e);
//        生成令牌
            Map<String, Object> claims=new HashMap<>();
            claims.put("id", e.getId());
            claims.put("username", e.getUsername());
            String jwt = JwtUtils.generateJwt(claims);
            return new LoginInfo(e.getId(), e.getUsername(), e.getNickname(), jwt);
        }
//        3.用户不存在：返回null
        return null;
    }

    @Override
    public User getProfile(Integer id) {
        return userMapper.getById(id);
    }

    @Override
    public void updateProfile(User user) {
        user.setUpdateTime(LocalDateTime.now());
        userMapper.updateProfile(user);
    }

}
