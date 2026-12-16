package com.itheima.controller;

import com.itheima.pojo.LogQueryParam;
import com.itheima.pojo.OperateLog;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.LogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
@Tag(name = "操作日志", description = "后台操作日志查询（需登录）")
public class LogController {
    @Autowired
    private LogService logService;

    @Operation(summary = "分页查询操作日志", description = "可按操作人、操作类型、时间范围筛选")
    @GetMapping("/log/page")
    public Result page(LogQueryParam logQueryParam){
        PageResult<OperateLog> pageResult= logService.page(logQueryParam);
        return Result.success(pageResult);

    }

}
