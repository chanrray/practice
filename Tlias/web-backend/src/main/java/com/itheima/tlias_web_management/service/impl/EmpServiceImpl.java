package com.itheima.tlias_web_management.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.tlias_web_management.mapper.EmpExprMapper;
import com.itheima.tlias_web_management.mapper.EmpMapper;
import com.itheima.tlias_web_management.pojo.teacher.*;
import com.itheima.tlias_web_management.pojo.PageResult;
import com.itheima.tlias_web_management.service.EmpOperateLogService;
import com.itheima.tlias_web_management.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpOperateLogService empOperateLogService;

    @Override
    public PageResult<Emp> pageList(EmpQueryParam empQueryParam) {
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
        //1.定义的sql语句结尾不能有分号; 2.仅能对紧跟在其后的第一个查询语句进行分页处理 3.在紧跟查询前提下自动清除分页参数
        List<Emp> empList = empMapper.getByFilter(empQueryParam);
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    @Transactional(rollbackFor = Exception.class)
    //事务管理默认只有RuntimeException才会回滚
    @Override
    public void add(Emp emp) {
        try {   //保存员工基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);
            //批量保存员工工作经历信息
            Integer empId = emp.getId();
            List<EmpExpr> empExprList = emp.getEmpExprList();
            if (!CollectionUtils.isEmpty(empExprList)) {
                //遍历传递empId
                empExprList.forEach(empExpr -> empExpr.setEmpId(empId));
                empExprMapper.insertBatch(empExprList);
            }
            //没有记录失败原因
        } finally {
            EmpOperateLog empOperateLog = new EmpOperateLog(null, LocalDateTime.now(), "新增员工：" + emp);
            empOperateLogService.insert(empOperateLog);
        }

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<Integer> ids) {
        //没有删除oss图片
        empMapper.deleteByIds(ids);
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getById(Integer id) {
        //没有判断null
        Emp emp = empMapper.getById(id);
        emp.setEmpExprList(empExprMapper.getByEmpId(id));
        return emp;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
        //修改员工基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        //先删除员工工作经历信息再添加
        //empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        empExprMapper.deleteByEmpIds(Collections.singletonList(emp.getId()));
        Integer empId = emp.getId();
        List<EmpExpr> empExprList = emp.getEmpExprList();
        if (!CollectionUtils.isEmpty(empExprList)) {
            empExprList.forEach(empExpr -> empExpr.setEmpId(empId));
            empExprMapper.insertBatch(empExprList);
        }
    }

    @Override
    public List<EmpSimple> getAllEmp() {
        List<EmpSimple> empList = empMapper.getAllEmp();
        return empList;
    }
}
