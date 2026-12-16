package com.itheima.mapper;

import com.itheima.pojo.Tag;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 标签 Mapper
 */
@Mapper
public interface TagMapper {

    /**
     * 查询全部标签
     */
    @Select("select id, name, create_time, update_time from tag order by update_time desc")
    List<Tag> findAll();

    /**
     * 根据 id 查询标签
     */
    @Select("select id, name, create_time, update_time from tag where id = #{id}")
    Tag getById(Integer id);

    /**
     * 新增标签
     */
    @Insert("insert into tag(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    void insert(Tag tag);

    /**
     * 修改标签
     */
    @Update("update tag set name = #{name}, update_time = #{updateTime} where id = #{id}")
    void update(Tag tag);

    /**
     * 根据 id 删除标签
     */
    @Delete("delete from tag where id = #{id}")
    void deleteById(Integer id);
}
