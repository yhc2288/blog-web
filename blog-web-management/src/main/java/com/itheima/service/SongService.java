package com.itheima.service;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Song;
import com.itheima.pojo.SongQueryParam;

public interface SongService {

    /*管理端：歌曲分页查询*/
    PageResult<Song> page(SongQueryParam songQueryParam);

    /*新增歌曲*/
    void add(Song song);

    /*修改歌曲*/
    void update(Song song);

    /*根据 id 删除歌曲*/
    void deleteById(Integer id);
}
