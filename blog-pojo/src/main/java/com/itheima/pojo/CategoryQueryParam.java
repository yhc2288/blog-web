package com.itheima.pojo;

import lombok.Data;

/**
 * 分类分页/条件查询参数
 */
@Data
public class CategoryQueryParam {
    private Integer page = 1;      // 页码
    private Integer pageSize = 10; // 每页条数
    private String name;           // 分类名称 (模糊匹配)
}
