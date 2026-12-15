package com.itheima.tlias_web_management.controller;

import com.itheima.tlias_web_management.integration.oss.OssS3Operator;
import com.itheima.tlias_web_management.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Objects;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    @Autowired
    private OssS3Operator ossS3Operator;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        String fileName = file.getOriginalFilename();
        log.info("文件上传：{}", fileName);
        String extensionName = Objects.requireNonNull(fileName).substring(fileName.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + extensionName;
        String url = ossS3Operator.upload(file.getBytes(), newFileName);
        return Result.success(url);
    }
}
