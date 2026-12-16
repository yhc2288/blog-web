package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.utils.AliyunOSSOperator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@Slf4j
@Tag(name = "文件上传", description = "阿里云 OSS 文件上传接口")
public class UploadController {
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @Operation(summary = "上传文件到 OSS", description = "支持图片等文件上传，返回可直接访问的公网 URL")
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("file: {}", file.getOriginalFilename());/*获取文件原始名称*/
//        将文件交给OSS存储管理
        String url =aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件地址OSS：{}",url);
        return Result.success(url);

    }
}
