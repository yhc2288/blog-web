package com.itheima.pojo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 合集（系列）：分类下一组按顺序连载的文章
 */
@Data
public class Series {
    private Integer id;          // ID, 主键
    private String name;         // 合集名称
    private String description;  // 合集简介
    private String coverImage;   // 封面图 URL
    private Integer categoryId;  // 所属分类 ID
    private Integer sortOrder;   // 排序值（越小越靠前）
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间

    // ===== 以下为非数据库字段, 仅用于接口回显 =====
    private String categoryName;      // 分类名称
    private Integer articleCount;     // 合集下已发布文章数
    private List<Article> articles;   // 合集下按章节顺序排列的文章（详情回显）
}
