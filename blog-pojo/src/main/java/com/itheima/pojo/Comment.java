package com.itheima.pojo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 评论
 */
@Data
public class Comment {
    private Integer id;          // ID, 主键
    private Integer articleId;   // 文章 ID
    private String nickname;      // 评论人昵称
    private String email;         // 评论人邮箱
    private String content;       // 评论内容
    private Integer status;       // 状态: 0 待审核, 1 已通过, 2 已拒绝
    private LocalDateTime createTime; // 评论时间

    // ===== 非数据库字段 =====
    private String articleTitle;  // 所属文章标题 (后台列表回显)
}
