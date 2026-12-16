package com.itheima.service.impl;

import com.itheima.mapper.TagMapper;
import com.itheima.pojo.Tag;
import com.itheima.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TagServiceImpl implements TagService {

    @Autowired
    private TagMapper tagMapper;

    @Override
    public List<Tag> findAll() {
        return tagMapper.findAll();
    }

    @Override
    public void add(Tag tag) {
        tag.setCreateTime(LocalDateTime.now());
        tag.setUpdateTime(LocalDateTime.now());
        tagMapper.insert(tag);
    }

    @Override
    public void update(Tag tag) {
        tag.setUpdateTime(LocalDateTime.now());
        tagMapper.update(tag);
    }

    @Override
    public void deleteById(Integer id) {
        tagMapper.deleteById(id);
    }
}
