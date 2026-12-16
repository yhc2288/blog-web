package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 标签
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tag {
    private Integer id;          // ID, 主键
    private String name;        // 标签名称
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
}
