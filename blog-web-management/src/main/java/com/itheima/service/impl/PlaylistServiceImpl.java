package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.exception.BusinessException;
import com.itheima.mapper.PlaylistMapper;
import com.itheima.mapper.SongMapper;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Playlist;
import com.itheima.pojo.PlaylistQueryParam;
import com.itheima.service.PlaylistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PlaylistServiceImpl implements PlaylistService {

    @Autowired
    private PlaylistMapper playlistMapper;
    @Autowired
    private SongMapper songMapper;

    /**
     * 管理端分页查询
     */
    @Override
    public PageResult<Playlist> page(PlaylistQueryParam playlistQueryParam) {
        PageHelper.startPage(playlistQueryParam.getPage(), playlistQueryParam.getPageSize());
        List<Playlist> playlistList = playlistMapper.list(playlistQueryParam);
        Page<Playlist> p = (Page<Playlist>) playlistList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    @Override
    public List<Playlist> listAll() {
        return playlistMapper.listAll();
    }

    /**
     * 游客端默认歌单：启用状态中排序最靠前的一个，附带歌曲列表
     */
    @Override
    public Playlist getDefaultWithSongs() {
        Playlist playlist = playlistMapper.getDefault();
        if (playlist == null) {
            return null;
        }
        playlist.setSongs(songMapper.listByPlaylistId(playlist.getId()));
        return playlist;
    }

    @Override
    public Playlist getById(Integer id) {
        return playlistMapper.getById(id);
    }

    @Override
    public void add(Playlist playlist) {
        playlist.setCreateTime(LocalDateTime.now());
        playlist.setUpdateTime(LocalDateTime.now());
        if (playlist.getSortOrder() == null) {
            playlist.setSortOrder(0);
        }
        if (playlist.getEnabled() == null) {
            playlist.setEnabled(1);
        }
        playlistMapper.insert(playlist);
    }

    @Override
    public void update(Playlist playlist) {
        playlist.setUpdateTime(LocalDateTime.now());
        playlistMapper.update(playlist);
    }

    /**
     * 删除歌单：先清空歌单下的歌曲，避免留下无法归属的歌曲数据
     */
    @Override
    @Transactional
    public void deleteById(Integer id) {
        Playlist playlist = playlistMapper.getById(id);
        if (playlist == null) {
            throw new BusinessException("歌单不存在");
        }
        songMapper.deleteByPlaylistId(id);
        playlistMapper.deleteById(id);
    }
}
