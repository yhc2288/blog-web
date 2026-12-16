package com.itheima.mapper;

import com.itheima.pojo.ArticleLike;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 文章点赞记录 Mapper
 */
@Mapper
public interface ArticleLikeMapper {

    /**
     * 该访客对该文章是否已点赞
     */
    boolean existsLike(@Param("articleId") Integer articleId, @Param("visitorIp") String visitorIp);

    /**
     * 新增点赞记录
     */
    int insertLike(ArticleLike like);

    /**
     * 取消点赞（删除记录）
     */
    int deleteLike(@Param("articleId") Integer articleId, @Param("visitorIp") String visitorIp);
}
