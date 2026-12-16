package com.itheima.mapper;

import com.itheima.pojo.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CategoryMapper {

    /**
     * 查询全部分类
     */
    @Select("select id, name, description, create_time, update_time from category order by update_time desc")
    List<Category> findAll();

    /**
     * 根据 id 删除分类
     */
    @Delete("delete from category where id = #{id}")
    void deleteById(Integer id);

    /**
     * 新增分类
     */
    @Insert("insert into category(name, description, create_time, update_time) " +
            "values(#{name}, #{description}, #{createTime}, #{updateTime})")
    void insert(Category category);

    /**
     * 根据 id 查询分类
     */
    @Select("select id, name, description, create_time, update_time from category where id = #{id}")
    Category getById(Integer id);

    /**
     * 修改分类
     */
    @Update("update category set name = #{name}, description = #{description}, update_time = #{updateTime} where id = #{id}")
    void update(Category category);

    /**
     * 统计该分类下的文章数量
     */
    @Select("select count(*) from article where category_id = #{categoryId}")
    Integer countArticles(Integer categoryId);
}
