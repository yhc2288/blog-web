package com.itheima.pojo;

import lombok.Data;

/**
 * 合集分页/条件查询参数
 */
@Data
public class SeriesQueryParam {
    private Integer page = 1;      // 页码
    private Integer pageSize = 10; // 每页条数
    private String keyword;        // 合集名称模糊匹配
    private Integer categoryId;    // 所属分类 ID
}
