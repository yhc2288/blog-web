package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 文章点赞记录（按访客 IP 防重复）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticleLike {
    private Integer articleId;      // 文章 ID
    private String visitorIp;       // 访客 IP
    private LocalDateTime createTime; // 点赞时间
}
