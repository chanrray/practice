package com.itheima.tlias_web_management.exception;

import com.itheima.tlias_web_management.integration.oss.OssS3Exception;
import com.itheima.tlias_web_management.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(OssS3Exception.class)
    public Result handleException(OssS3Exception e) {
        log.error("上传文件出错", e);
        return Result.error("上传文件失败");
    }

    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        log.error("程序出错了", e);
        return Result.error(e.getMessage());
    }
}
