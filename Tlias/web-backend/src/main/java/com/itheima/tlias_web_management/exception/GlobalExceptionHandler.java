package com.itheima.tlias_web_management.exception;

import com.itheima.tlias_web_management.integration.oss.OssS3Exception;
import com.itheima.tlias_web_management.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public Result handleException(OssS3Exception e) {
        log.error("上传文件出错", e);
        return Result.error("上传文件失败，请联系管理员");
    }

    @ExceptionHandler
    public Result handleMaxUploadSize(MaxUploadSizeExceededException e) {
        log.error("上传文件太大", e);
        return Result.error("上传文件过大，请选择小于5MB的文件");
    }

    @ExceptionHandler
    public Result handleException(Exception e) {
        log.error("程序出错了", e);
        return Result.error("系统出错，请联系管理员");
    }

    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e) {
        log.error("重复值错误", e);
        String message = e.getMessage();
        //依赖数据库异常信息格式，用message.contains更好
        Pattern pattern = Pattern.compile("Key \\((.+?)\\)=\\((.+?)\\)");
        Matcher matcher = pattern.matcher(message);
        if (matcher.find()) {
            String field = matcher.group(1);
            String value = matcher.group(2);
            return Result.error(field + "：" + value + " 已存在");
        }
        return Result.error("数据已存在，请联系管理员");
    }
}
