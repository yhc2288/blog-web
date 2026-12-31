package com.itheima.pojo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 歌单：一组按顺序排列的歌曲，游客端默认取启用且排序最靠前的一个
 */
@Data
public class Playlist {
    private Integer id;          // ID, 主键
    private String name;         // 歌单名称
    private String description;  // 歌单简介
    private String coverImage;   // 封面图 URL
    private Integer sortOrder;   // 排序值（越小越靠前）
    private Integer enabled;     // 是否启用: 1 启用, 0 停用
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间

    // ===== 以下为非数据库字段, 仅用于接口回显 =====
    private Integer songCount;   // 歌单下歌曲数
    private List<Song> songs;    // 歌单下按排序排列的歌曲（游客端默认歌单回显）
}
