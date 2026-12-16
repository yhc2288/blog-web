package com.itheima.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 文章分页/条件查询参数
 */
@Data
public class ArticleQueryParam {
    private Integer page = 1;      // 页码
    private Integer pageSize = 10; // 每页条数
    private String title;         // 标题模糊匹配（向后兼容保留）
    private String keyword;       // 全文搜索：同时匹配 title 和 content（优先级高于 title）
    private Integer categoryId;    // 分类 ID
    private Integer tagId;        // 标签 ID（游客端按标签筛选）
    private Integer status;        // 状态: 0 草稿, 1 已发布
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;       // 发布时间范围 - 开始
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;         // 发布时间范围 - 结束
}
