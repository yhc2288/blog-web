package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 文章分类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    private Integer id;          // ID, 主键
    private String name;         // 分类名称
    private String description;   // 分类描述
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
}
