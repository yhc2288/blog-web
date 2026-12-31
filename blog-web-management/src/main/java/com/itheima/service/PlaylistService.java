package com.itheima.service;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Playlist;
import com.itheima.pojo.PlaylistQueryParam;

import java.util.List;

public interface PlaylistService {

    /*管理端：歌单分页查询*/
    PageResult<Playlist> page(PlaylistQueryParam playlistQueryParam);

    /*管理端：全部歌单（下拉选项）*/
    List<Playlist> listAll();

    /*游客端：默认歌单，含按排序排列的歌曲*/
    Playlist getDefaultWithSongs();

    /*管理端：根据 id 查询歌单（编辑回显）*/
    Playlist getById(Integer id);

    /*新增歌单*/
    void add(Playlist playlist);

    /*修改歌单*/
    void update(Playlist playlist);

    /*根据 id 删除歌单（歌单下的歌曲一并删除）*/
    void deleteById(Integer id);
}
