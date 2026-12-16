package com.itheima.service;

import com.itheima.pojo.Category;

import java.util.List;

public interface CategoryService {
    /*查询所有的部门数据*/
    List<Category> findAll();
    /*根据id删除部门*/
    void deleteById(Integer id);

//    新增部门
    void add(Category category);
//根据id查询部门数据
    Category getById(Integer deptId);

//    修改部门
    void update(Category category);
}
