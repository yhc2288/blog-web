package com.itheima.pojo;

import lombok.Data;

/**
 * 歌曲分页/条件查询参数
 */
@Data
public class SongQueryParam {
    private Integer page = 1;       // 页码
    private Integer pageSize = 10;  // 每页条数
    private String keyword;         // 歌曲标题 / 歌手模糊匹配
    private Integer playlistId;     // 所属歌单 ID
}
