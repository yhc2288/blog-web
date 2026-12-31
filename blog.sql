-- =============================================================
-- 个人博客系统 建库建表脚本
-- 数据库: blog   字符集: utf8mb4
-- 说明: 命名风格沿用原 tlias 项目 (下划线命名, 驼峰映射已在 yaml 开启)
-- =============================================================

CREATE DATABASE IF NOT EXISTS blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE blog;

-- -------------------------------------------------------------
-- 1. 博主账户表 (博客为单用户, 即作者本人)
-- -------------------------------------------------------------
CREATE TABLE user (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    username    VARCHAR(50)  NOT NULL UNIQUE    COMMENT '登录用户名',
    password    VARCHAR(100) NOT NULL           COMMENT '密码 (MVP 先存明文, 后续可升级为 BCrypt 加密)',
    nickname    VARCHAR(50)  NOT NULL           COMMENT '昵称',
    avatar      VARCHAR(500)                    COMMENT '头像 URL',
    bio         VARCHAR(500)                    COMMENT '个人简介',
    skills      VARCHAR(255)                    COMMENT '爱好/擅长(逗号分隔标签)',
    create_time DATETIME                        COMMENT '创建时间',
    update_time DATETIME                        COMMENT '修改时间'
) COMMENT '博主账户表';

-- -------------------------------------------------------------
-- 2. 文章分类表
-- -------------------------------------------------------------
CREATE TABLE category (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    name        VARCHAR(50)  NOT NULL           COMMENT '分类名称',
    description VARCHAR(200)                    COMMENT '分类描述',
    create_time DATETIME                        COMMENT '创建时间',
    update_time DATETIME                        COMMENT '修改时间'
) COMMENT '文章分类表';

-- -------------------------------------------------------------
-- 3. 标签表
-- -------------------------------------------------------------
CREATE TABLE tag (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    name        VARCHAR(50)  NOT NULL           COMMENT '标签名称',
    create_time DATETIME                        COMMENT '创建时间',
    update_time DATETIME                        COMMENT '修改时间'
) COMMENT '标签表';

-- -------------------------------------------------------------
-- 4. 合集（系列）表：分类下的一组连载文章
--    sort_order: 合集排序值（越小越靠前）
-- -------------------------------------------------------------
CREATE TABLE series (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    name        VARCHAR(100) NOT NULL           COMMENT '合集名称',
    description VARCHAR(500)                    COMMENT '合集简介',
    cover_image VARCHAR(500)                    COMMENT '封面图 URL',
    category_id INT                             COMMENT '所属分类 ID',
    sort_order  INT          DEFAULT 0          COMMENT '排序值 (越小越靠前)',
    create_time DATETIME                        COMMENT '创建时间',
    update_time DATETIME                        COMMENT '修改时间',
    INDEX idx_series_category (category_id),
    CONSTRAINT fk_series_category FOREIGN KEY (category_id)
        REFERENCES category (id) ON DELETE SET NULL
) COMMENT '文章合集（系列）表';

-- -------------------------------------------------------------
-- 5. 文章表
--    status: 0 草稿, 1 已发布
--    series_id / chapter_order: 所属合集与合集内的连载顺序
-- -------------------------------------------------------------
CREATE TABLE article (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    title       VARCHAR(100) NOT NULL           COMMENT '文章标题',
    summary     VARCHAR(300)                    COMMENT '文章摘要',
    cover_image VARCHAR(500)                    COMMENT '封面图 URL',
    content     LONGTEXT                        COMMENT '正文 (Markdown)',
    category_id INT                             COMMENT '分类 ID',
    series_id   INT                             COMMENT '所属合集 ID',
    chapter_order INT        DEFAULT NULL       COMMENT '合集内连载顺序 (从 1 开始)',
    status      TINYINT      DEFAULT 0          COMMENT '状态: 0 草稿, 1 已发布',
    view_count  INT          DEFAULT 0          COMMENT '浏览量',
    like_count  INT          DEFAULT 0          COMMENT '点赞数',
    create_time DATETIME                        COMMENT '创建时间',
    update_time DATETIME                        COMMENT '修改时间',
    INDEX idx_article_category (category_id),
    INDEX idx_article_series (series_id),
    INDEX idx_article_status (status),
    CONSTRAINT fk_article_category FOREIGN KEY (category_id)
        REFERENCES category (id) ON DELETE SET NULL,
    CONSTRAINT fk_article_series FOREIGN KEY (series_id)
        REFERENCES series (id) ON DELETE SET NULL
) COMMENT '文章表';

-- -------------------------------------------------------------
-- 6. 文章-标签 关联表 (多对多)
-- -------------------------------------------------------------
CREATE TABLE article_tag (
    article_id  INT NOT NULL COMMENT '文章 ID',
    tag_id      INT NOT NULL COMMENT '标签 ID',
    PRIMARY KEY (article_id, tag_id),
    CONSTRAINT fk_at_article FOREIGN KEY (article_id)
        REFERENCES article (id) ON DELETE CASCADE,
    CONSTRAINT fk_at_tag FOREIGN KEY (tag_id)
        REFERENCES tag (id) ON DELETE CASCADE
) COMMENT '文章标签关联表';

-- -------------------------------------------------------------
-- 7. 评论表
--    status: 0 待审核, 1 已通过, 2 已拒绝
-- -------------------------------------------------------------
CREATE TABLE comment (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    article_id  INT NOT NULL                    COMMENT '文章 ID',
    nickname    VARCHAR(50) NOT NULL           COMMENT '评论人昵称',
    email       VARCHAR(100)                    COMMENT '评论人邮箱',
    content     VARCHAR(500) NOT NULL           COMMENT '评论内容',
    status      TINYINT      DEFAULT 0          COMMENT '状态: 0 待审核, 1 已通过, 2 已拒绝',
    create_time DATETIME                        COMMENT '评论时间',
    INDEX idx_comment_article (article_id),
    CONSTRAINT fk_comment_article FOREIGN KEY (article_id)
        REFERENCES article (id) ON DELETE CASCADE
) COMMENT '评论表';

-- -------------------------------------------------------------
-- 8. 文章点赞记录表（按访客 IP 防重复点赞）
-- -------------------------------------------------------------
CREATE TABLE article_like (
    article_id  INT          NOT NULL COMMENT '文章 ID',
    visitor_ip  VARCHAR(64)  NOT NULL COMMENT '访客 IP',
    create_time DATETIME              COMMENT '点赞时间',
    PRIMARY KEY (article_id, visitor_ip),
    CONSTRAINT fk_al_article FOREIGN KEY (article_id)
        REFERENCES article (id) ON DELETE CASCADE
) COMMENT '文章点赞记录表';

-- -------------------------------------------------------------
-- 9. 操作日志表 (沿用原项目 AOP 操作日志)
-- -------------------------------------------------------------
CREATE TABLE operate_log (
    id               INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    operate_user_id  INT                            COMMENT '操作人 ID',
    operate_time     DATETIME                        COMMENT '操作时间',
    class_name       VARCHAR(200)                    COMMENT '操作类名',
    method_name      VARCHAR(100)                    COMMENT '操作方法名',
    method_params    VARCHAR(1000)                   COMMENT '操作方法参数',
    return_value     VARCHAR(1000)                   COMMENT '操作返回值',
    cost_time        BIGINT                          COMMENT '操作耗时 (毫秒)',
    operate_user_name VARCHAR(50)                    COMMENT '操作人昵称'
) COMMENT '操作日志表';

-- -------------------------------------------------------------
-- 10. 歌单表
--    enabled: 1 启用, 0 停用（游客端取启用且排序最靠前的歌单）
-- -------------------------------------------------------------
CREATE TABLE playlist (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    name        VARCHAR(100) NOT NULL           COMMENT '歌单名称',
    description VARCHAR(500)                    COMMENT '歌单简介',
    cover_image VARCHAR(500)                    COMMENT '封面图 URL',
    sort_order  INT          DEFAULT 0          COMMENT '排序值 (越小越靠前)',
    enabled     TINYINT      DEFAULT 1          COMMENT '是否启用: 1 启用, 0 停用',
    create_time DATETIME                        COMMENT '创建时间',
    update_time DATETIME                        COMMENT '修改时间',
    INDEX idx_playlist_sort (sort_order)
) COMMENT '歌单表';

-- -------------------------------------------------------------
-- 11. 歌曲表
--    audio_url 支持完整 URL 或站点内相对路径，duration 单位秒
-- -------------------------------------------------------------
CREATE TABLE song (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    playlist_id INT          NOT NULL           COMMENT '所属歌单 ID',
    title       VARCHAR(100) NOT NULL           COMMENT '歌曲标题',
    artist      VARCHAR(100)                    COMMENT '歌手',
    cover_image VARCHAR(500)                    COMMENT '封面图 URL',
    audio_url   VARCHAR(1000) NOT NULL          COMMENT '音频地址 (URL 或相对路径)',
    duration    INT          DEFAULT 0          COMMENT '时长 (秒)',
    sort_order  INT          DEFAULT 0          COMMENT '排序值 (越小越靠前)',
    create_time DATETIME                        COMMENT '创建时间',
    update_time DATETIME                        COMMENT '修改时间',
    INDEX idx_song_playlist (playlist_id),
    CONSTRAINT fk_song_playlist FOREIGN KEY (playlist_id)
        REFERENCES playlist (id) ON DELETE CASCADE
) COMMENT '歌曲表';

-- =============================================================
-- 初始化测试数据
-- =============================================================

-- 博主账户: 用户名 admin / 密码 123456 (登录后自行修改)
INSERT INTO user (username, password, nickname, bio, create_time, update_time)
VALUES ('admin', '123456', '我的博客', '这个人很懒，什么都没写～', NOW(), NOW());

-- 初始分类
INSERT INTO category (name, description, create_time, update_time)
VALUES ('随笔', '日常碎碎念', NOW(), NOW()),
       ('技术', '后端开发笔记', NOW(), NOW());

-- 初始标签
INSERT INTO tag (name, create_time, update_time)
VALUES ('Java', NOW(), NOW()),
       ('Spring Boot', NOW(), NOW());

-- 默认歌单（游客端音乐播放器取用）
-- 音频示例文件放在前端 public/audio 下，后台可改成任意可访问的音频 URL
INSERT INTO playlist (name, description, cover_image, sort_order, enabled, create_time, update_time)
VALUES ('深夜代码', '写代码时循环的那几首', '', 1, 1, NOW(), NOW());

INSERT INTO song (playlist_id, title, artist, cover_image, audio_url, duration, sort_order, create_time, update_time)
VALUES (1, '星尘', 'Nova Studio', '', '/audio/nova-demo.wav', 8, 1, NOW(), NOW()),
       (1, '夜航', 'Nova Studio', '', '/audio/nova-night.wav', 8, 2, NOW(), NOW());

-- =============================================================
-- 已有数据库升级脚本（全新建库无需执行；按需取消注释后单独执行）
-- =============================================================
-- CREATE TABLE series (
--     id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
--     name        VARCHAR(100) NOT NULL           COMMENT '合集名称',
--     description VARCHAR(500)                    COMMENT '合集简介',
--     cover_image VARCHAR(500)                    COMMENT '封面图 URL',
--     category_id INT                             COMMENT '所属分类 ID',
--     sort_order  INT          DEFAULT 0          COMMENT '排序值 (越小越靠前)',
--     create_time DATETIME                        COMMENT '创建时间',
--     update_time DATETIME                        COMMENT '修改时间',
--     INDEX idx_series_category (category_id),
--     CONSTRAINT fk_series_category FOREIGN KEY (category_id)
--         REFERENCES category (id) ON DELETE SET NULL
-- ) COMMENT '文章合集（系列）表';
--
-- ALTER TABLE article
--     ADD COLUMN series_id     INT DEFAULT NULL COMMENT '所属合集 ID' AFTER category_id,
--     ADD COLUMN chapter_order INT DEFAULT NULL COMMENT '合集内连载顺序 (从 1 开始)' AFTER series_id,
--     ADD INDEX idx_article_series (series_id),
--     ADD CONSTRAINT fk_article_series FOREIGN KEY (series_id)
--         REFERENCES series (id) ON DELETE SET NULL;

-- -------------------------------------------------------------
-- 音乐功能升级（已建库执行这一段，全新建库无需执行）
-- 说明: 使用 CREATE TABLE IF NOT EXISTS，可重复执行不报错
-- -------------------------------------------------------------
-- CREATE TABLE IF NOT EXISTS playlist (
--     id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
--     name        VARCHAR(100) NOT NULL           COMMENT '歌单名称',
--     description VARCHAR(500)                    COMMENT '歌单简介',
--     cover_image VARCHAR(500)                    COMMENT '封面图 URL',
--     sort_order  INT          DEFAULT 0          COMMENT '排序值 (越小越靠前)',
--     enabled     TINYINT      DEFAULT 1          COMMENT '是否启用: 1 启用, 0 停用',
--     create_time DATETIME                        COMMENT '创建时间',
--     update_time DATETIME                        COMMENT '修改时间',
--     INDEX idx_playlist_sort (sort_order)
-- ) COMMENT '歌单表';
--
-- CREATE TABLE IF NOT EXISTS song (
--     id          INT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
--     playlist_id INT          NOT NULL           COMMENT '所属歌单 ID',
--     title       VARCHAR(100) NOT NULL           COMMENT '歌曲标题',
--     artist      VARCHAR(100)                    COMMENT '歌手',
--     cover_image VARCHAR(500)                    COMMENT '封面图 URL',
--     audio_url   VARCHAR(1000) NOT NULL          COMMENT '音频地址 (URL 或相对路径)',
--     duration    INT          DEFAULT 0          COMMENT '时长 (秒)',
--     sort_order  INT          DEFAULT 0          COMMENT '排序值 (越小越靠前)',
--     create_time DATETIME                        COMMENT '创建时间',
--     update_time DATETIME                        COMMENT '修改时间',
--     INDEX idx_song_playlist (playlist_id),
--     CONSTRAINT fk_song_playlist FOREIGN KEY (playlist_id)
--         REFERENCES playlist (id) ON DELETE CASCADE
-- ) COMMENT '歌曲表';

