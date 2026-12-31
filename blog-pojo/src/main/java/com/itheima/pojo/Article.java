package com.itheima.pojo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 文章
 */
@Data
public class Article {
    private Integer id;          // ID, 主键
    private String title;        // 文章标题
    private String summary;      // 文章摘要
    private String coverImage;   // 封面图 URL
    private String content;      // 正文 (Markdown)
    private Integer categoryId;   // 分类 ID
    private Integer seriesId;    // 所属合集 ID（可空）
    private Integer chapterOrder; // 在合集内的连载顺序（从 1 开始，可空）
    private Integer status;      // 状态: 0 草稿, 1 已发布
    private Integer viewCount;    // 浏览量
    private Integer likeCount;    // 点赞数
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间

    // ===== 以下为非数据库字段, 仅用于接口回显 / 提交传参 =====
    private String categoryName;   // 分类名称 (列表回显)
    private String seriesName;     // 合集名称 (详情 / 列表回显)
    private List<Integer> tagIds;  // 关联标签 ID (新增/编辑时提交)
    private List<Tag> tags;        // 关联标签 (文章详情回显)
    private Boolean liked;         // 当前访客是否已点赞 (游客端详情回显)
    private Boolean syncSeries;    // 编辑页提交时置 true，表示 seriesId / chapterOrder 全量覆盖（含置空）
}
