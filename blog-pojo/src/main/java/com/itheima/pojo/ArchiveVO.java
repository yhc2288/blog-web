package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 归档 VO：按年-月分组的文章统计
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArchiveVO {
    private Integer year;   // 年份，如 2026
    private Integer month;  // 月份，如 12
    private Integer count;  // 该月文章数
}
