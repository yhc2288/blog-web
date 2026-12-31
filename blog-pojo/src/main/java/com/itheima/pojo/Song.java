package com.itheima.pojo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 歌曲：归属于某个歌单，音频地址可以是完整 URL 也可以是站点内相对路径
 */
@Data
public class Song {
    private Integer id;          // ID, 主键
    private Integer playlistId;  // 所属歌单 ID
    private String title;        // 歌曲标题
    private String artist;       // 歌手
    private String coverImage;   // 封面图 URL
    private String audioUrl;     // 音频地址（URL 或相对路径）
    private Integer duration;    // 时长（秒）
    private Integer sortOrder;   // 排序值（越小越靠前）
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间

    // ===== 以下为非数据库字段, 仅用于接口回显 =====
    private String playlistName; // 所属歌单名称
}
