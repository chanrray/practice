package com.itheima.tlias_web_management.controller;

import com.itheima.tlias_web_management.pojo.PageResult;
import com.itheima.tlias_web_management.pojo.Result;
import com.itheima.tlias_web_management.pojo.student.Clazz;
import com.itheima.tlias_web_management.pojo.student.ClazzQueryParam;
import com.itheima.tlias_web_management.pojo.student.ClazzSimple;
import com.itheima.tlias_web_management.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {
    @Autowired
    private ClazzService clazzService;

    @GetMapping
    public Result pageList(ClazzQueryParam clazzQueryParam) {
        log.info("分页查询班级：{}", clazzQueryParam);
        PageResult<Clazz> pageResult = clazzService.pageList(clazzQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result add(@RequestBody Clazz clazz) {
        log.info("新增班级：{}", clazz);
        clazzService.add(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据ID查询班级：{}", id);
        ClazzSimple clazzSimple = clazzService.getById(id);
        return Result.success(clazzSimple);
    }

    @PutMapping
    public Result update(@RequestBody ClazzSimple clazzSimple) {
        log.info("修改班级信息：{}", clazzSimple);
        clazzService.update(clazzSimple);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("根据ID删除班级：{}", id);
        if (clazzService.deleteById(id)) {
            return Result.success();
        } else {
            return Result.error("对不起，当前部门下有员工，不能直接删除！");
        }
    }

    @GetMapping("/list")
    public Result getAllClazz() {
        log.info("查询全部班级");
        List<ClazzSimple> clazzList = clazzService.getAllClazz();
        return Result.success(clazzList);
    }
}
