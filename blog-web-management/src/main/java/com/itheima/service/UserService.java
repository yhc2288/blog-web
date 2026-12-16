package com.itheima.service;

import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.Result;
import com.itheima.pojo.User;

public interface UserService {

    LoginInfo login(User user);

    /**
     * 获取指定用户的资料
     */
    User getProfile(Integer id);

    /**
     * 修改指定用户的资料
     */
    void updateProfile(User user);
}
