package com.itheima.tlias_web_management.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.tlias_web_management.mapper.EmpExprMapper;
import com.itheima.tlias_web_management.mapper.EmpMapper;
import com.itheima.tlias_web_management.pojo.Emp;
import com.itheima.tlias_web_management.pojo.EmpExpr;
import com.itheima.tlias_web_management.pojo.EmpQueryParam;
import com.itheima.tlias_web_management.pojo.PageResult;
import com.itheima.tlias_web_management.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
        //1.定义的sql语句结尾不能有分号; 2.仅能对紧跟在其后的第一个查询语句进行分页处理 3.自动关闭流清除分页参数
        List<Emp> empList = empMapper.list(empQueryParam);
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(), p.getResult());
    }

    @Override
    public void save(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);
        List<EmpExpr> empExprList = emp.getEmpExprList();
        if (!CollectionUtils.isEmpty(empExprList)) {
            //传递empId
            empExprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.insertBatch(empExprList);
        }

    }
}
