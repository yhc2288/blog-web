package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.Song;
import com.itheima.pojo.SongQueryParam;
import com.itheima.service.SongService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 歌曲接口（仅管理端，游客端通过默认歌单接口获取歌曲列表）
 */
@Slf4j
@RestController
@Tag(name = "歌曲", description = "歌曲管理（管理端 CRUD）")
public class SongController {

    @Autowired
    private SongService songService;

    /**
     * 后台歌曲分页查询
     */
    @Operation(summary = "后台歌曲分页查询", description = "管理端，支持 keyword（标题 / 歌手模糊）、playlistId 筛选")
    @GetMapping("/admin/songs")
    public Result page(SongQueryParam songQueryParam) {
        log.info("后台歌曲分页查询：{}", songQueryParam);
        PageResult<Song> pageResult = songService.page(songQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 新增歌曲
     */
    @Log
    @Operation(summary = "新增歌曲", description = "管理端；需传入 playlistId、title、audioUrl，可选 artist、coverImage、duration、sortOrder")
    @PostMapping("/admin/songs")
    public Result save(@RequestBody Song song) {
        log.info("新增歌曲：{}", song.getTitle());
        songService.add(song);
        return Result.success();
    }

    /**
     * 修改歌曲（也用于列表页调整排序，只传 id + sortOrder 即可）
     */
    @Log
    @Operation(summary = "修改歌曲", description = "管理端；按 id 更新歌曲信息，只传 id + sortOrder 时即调整排序")
    @PutMapping("/admin/songs")
    public Result update(@RequestBody Song song) {
        log.info("修改歌曲：{}", song.getId());
        songService.update(song);
        return Result.success();
    }

    /**
     * 根据 id 删除歌曲
     */
    @Log
    @Operation(summary = "删除歌曲", description = "管理端；按 id 删除歌曲")
    @DeleteMapping("/admin/songs/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除歌曲 id：{}", id);
        songService.deleteById(id);
        return Result.success();
    }
}
