package com.itheima.tlias_web_management.controller;

import com.itheima.tlias_web_management.pojo.teacher.Dept;
import com.itheima.tlias_web_management.pojo.Result;
import com.itheima.tlias_web_management.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {
    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result findAll() {
        log.info("查询全部部门");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据ID查询部门：{}", id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    @DeleteMapping
    public Result delete(Integer id) {
        log.info("根据ID删除部门：{}", id);
        if (deptService.deleteById(id)) {
            return Result.success();
        } else {
            return Result.error("对不起，当前部门下有员工，不能直接删除！");
        }
    }

    @PostMapping
    public Result add(@RequestBody Dept dept) {
        log.info("新增部门：{}", dept);
        deptService.add(dept);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody Dept dept) {
        log.info("修改部门：{}", dept);
        deptService.update(dept);
        return Result.success();
    }

}
