package com.itheima.mapper;

import com.itheima.pojo.Song;
import com.itheima.pojo.SongQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 歌曲 Mapper
 */
@Mapper
public interface SongMapper {

    /**
     * 管理端分页查询（可按歌单、关键词筛选）
     */
    List<Song> list(SongQueryParam songQueryParam);

    /**
     * 按歌单查询歌曲，游客端播放列表使用
     */
    List<Song> listByPlaylistId(Integer playlistId);

    /**
     * 新增歌曲，回填自增主键
     */
    void insert(Song song);

    /**
     * 修改歌曲
     */
    void update(Song song);

    /**
     * 根据 id 删除歌曲
     */
    void deleteById(Integer id);

    /**
     * 按歌单批量删除歌曲（删除歌单时先清空歌曲）
     */
    void deleteByPlaylistId(Integer playlistId);
}
