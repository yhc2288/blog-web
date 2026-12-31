package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.exception.BusinessException;
import com.itheima.mapper.SongMapper;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Song;
import com.itheima.pojo.SongQueryParam;
import com.itheima.service.SongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SongServiceImpl implements SongService {

    @Autowired
    private SongMapper songMapper;

    @Override
    public PageResult<Song> page(SongQueryParam songQueryParam) {
        PageHelper.startPage(songQueryParam.getPage(), songQueryParam.getPageSize());
        List<Song> songList = songMapper.list(songQueryParam);
        Page<Song> p = (Page<Song>) songList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    @Override
    public void add(Song song) {
        if (song.getPlaylistId() == null) {
            throw new BusinessException("请选择所属歌单");
        }
        if (song.getAudioUrl() == null || song.getAudioUrl().isBlank()) {
            throw new BusinessException("请填写音频地址");
        }
        song.setCreateTime(LocalDateTime.now());
        song.setUpdateTime(LocalDateTime.now());
        if (song.getSortOrder() == null) {
            song.setSortOrder(0);
        }
        if (song.getDuration() == null) {
            song.setDuration(0);
        }
        songMapper.insert(song);
    }

    @Override
    public void update(Song song) {
        song.setUpdateTime(LocalDateTime.now());
        songMapper.update(song);
    }

    @Override
    public void deleteById(Integer id) {
        songMapper.deleteById(id);
    }
}
