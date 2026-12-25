package com.itheima.tlias_web_management.controller;

import com.itheima.tlias_web_management.pojo.*;
import com.itheima.tlias_web_management.pojo.teacher.Emp;
import com.itheima.tlias_web_management.pojo.teacher.EmpQueryParam;
import com.itheima.tlias_web_management.pojo.teacher.EmpSimple;
import com.itheima.tlias_web_management.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;

    @GetMapping
    public Result pageList(EmpQueryParam empQueryParam) {
        log.info("分页查询员工：{}", empQueryParam);
        PageResult<Emp> pageResult = empService.pageList(empQueryParam);
        //没有排除empExprList字段，可自写注解，注意循环路径匹配
        return Result.success(pageResult);
    }

    @GetMapping("/list")
    public Result getAllEmp() {
        log.info("查询全部员工");
        List<EmpSimple> empList = empService.getAllEmp();
        return Result.success(empList);
    }

    @PostMapping
    public Result add(@RequestBody Emp emp) {
        log.info("新增员工：{}", emp);
        empService.add(emp);
        return Result.success();
    }

    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("批量删除员工：{}", ids);
        empService.delete(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据ID查询员工：{}", id);
        Emp emp = empService.getById(id);
        //没有排除deptName字段，empExprList可能为空不适用NON_NULL注解
        return Result.success(emp);
    }

    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工信息：{}", emp);
        empService.update(emp);
        return Result.success();
    }
}
