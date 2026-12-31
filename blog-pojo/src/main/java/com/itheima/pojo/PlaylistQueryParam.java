package com.itheima.pojo;

import lombok.Data;

/**
 * 歌单分页/条件查询参数
 */
@Data
public class PlaylistQueryParam {
    private Integer page = 1;      // 页码
    private Integer pageSize = 10; // 每页条数
    private String keyword;        // 歌单名称模糊匹配
    private Integer enabled;       // 是否启用: 1 启用, 0 停用
}
