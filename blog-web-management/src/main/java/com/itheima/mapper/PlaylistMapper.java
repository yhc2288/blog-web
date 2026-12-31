package com.itheima.mapper;

import com.itheima.pojo.Playlist;
import com.itheima.pojo.PlaylistQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 歌单 Mapper
 */
@Mapper
public interface PlaylistMapper {

    /**
     * 管理端分页查询（附歌曲数）
     */
    List<Playlist> list(PlaylistQueryParam playlistQueryParam);

    /**
     * 管理端下拉选项：全部歌单
     */
    List<Playlist> listAll();

    /**
     * 游客端默认歌单：启用状态中排序最靠前的一个
     */
    Playlist getDefault();

    /**
     * 根据 id 查询歌单（附歌曲数）
     */
    Playlist getById(Integer id);

    /**
     * 新增歌单，回填自增主键
     */
    void insert(Playlist playlist);

    /**
     * 修改歌单
     */
    void update(Playlist playlist);

    /**
     * 根据 id 删除歌单
     */
    void deleteById(Integer id);
}
