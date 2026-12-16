package com.itheima.mapper;

import com.itheima.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface UserMapper {

    @Select("select id, username, nickname from user where username=#{username} and password=#{password}")
    User getByUsernameAndPassword(User user);

    /**
     * 根据 id 查询用户资料（不含密码）
     */
    @Select("select id, username, nickname, avatar, bio, skills, create_time, update_time from user where id = #{id}")
    User getById(Integer id);

    /**
     * 修改用户资料（昵称、头像、简介、爱好/擅长）
     */
    @Update("update user set nickname = #{nickname}, avatar = #{avatar}, bio = #{bio}, skills = #{skills}, update_time = #{updateTime} where id = #{id}")
    void updateProfile(User user);
}
