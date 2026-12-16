package com.itheima.service;

import com.itheima.pojo.Tag;

import java.util.List;

public interface TagService {

    /**
     * 查询全部标签
     */
    List<Tag> findAll();

    /**
     * 新增标签
     */
    void add(Tag tag);

    /**
     * 修改标签
     */
    void update(Tag tag);

    /**
     * 根据 id 删除标签
     */
    void deleteById(Integer id);
}
