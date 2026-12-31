package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Playlist;
import com.itheima.pojo.PlaylistQueryParam;
import com.itheima.pojo.Result;
import com.itheima.service.PlaylistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 歌单接口
 * 游客端：/music/**          无需登录
 * 管理端：/admin/playlists/** 需要登录
 */
@Slf4j
@RestController
@Tag(name = "歌单", description = "歌单管理（游客端默认歌单 + 管理端 CRUD）")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    // ==================== 游客端 ====================

    /**
     * 默认歌单：启用状态中排序最靠前的一个，附带歌曲列表
     */
    @Operation(summary = "查询默认歌单", description = "游客端；返回启用状态中排序最靠前的歌单及其歌曲列表（无歌单时 data 为 null）")
    @GetMapping("/music/default-playlist")
    public Result defaultPlaylist() {
        log.info("查询游客端默认歌单");
        return Result.success(playlistService.getDefaultWithSongs());
    }

    // ==================== 管理端 ====================

    /**
     * 后台歌单分页查询
     */
    @Operation(summary = "后台歌单分页查询", description = "管理端，支持 keyword（名称模糊）、enabled 筛选")
    @GetMapping("/admin/playlists")
    public Result page(PlaylistQueryParam playlistQueryParam) {
        log.info("后台歌单分页查询：{}", playlistQueryParam);
        PageResult<Playlist> pageResult = playlistService.page(playlistQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 全部歌单（歌曲表单的歌单下拉选项）
     */
    @Operation(summary = "查询全部歌单", description = "管理端，返回全部歌单，用作歌曲表单的下拉选项")
    @GetMapping("/admin/playlists/all")
    public Result listAll() {
        log.info("查询全部歌单");
        return Result.success(playlistService.listAll());
    }

    /**
     * 后台歌单详情（编辑回显）
     */
    @Operation(summary = "后台歌单详情（编辑回显）", description = "管理端，返回歌单完整信息")
    @GetMapping("/admin/playlists/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("后台查询歌单 id：{}", id);
        return Result.success(playlistService.getById(id));
    }

    /**
     * 新增歌单
     */
    @Log
    @Operation(summary = "新增歌单", description = "管理端；需传入 name，可选 description、coverImage、sortOrder、enabled")
    @PostMapping("/admin/playlists")
    public Result save(@RequestBody Playlist playlist) {
        log.info("新增歌单：{}", playlist.getName());
        playlistService.add(playlist);
        return Result.success();
    }

    /**
     * 修改歌单（也用于列表页调整排序 / 启用状态，只传 id + sortOrder 或 id + enabled 即可）
     */
    @Log
    @Operation(summary = "修改歌单", description = "管理端；按 id 更新歌单信息，只传 id + sortOrder 时即调整排序，只传 id + enabled 即切换启用状态")
    @PutMapping("/admin/playlists")
    public Result update(@RequestBody Playlist playlist) {
        log.info("修改歌单：{}", playlist.getId());
        playlistService.update(playlist);
        return Result.success();
    }

    /**
     * 根据 id 删除歌单
     */
    @Log
    @Operation(summary = "删除歌单", description = "管理端；歌单下的歌曲会一并删除")
    @DeleteMapping("/admin/playlists/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除歌单 id：{}", id);
        playlistService.deleteById(id);
        return Result.success();
    }
}
