package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 文章-标签 关联表 (多对多, 无独立主键)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticleTag {
    private Integer articleId; // 文章 ID
    private Integer tagId;     // 标签 ID
}
