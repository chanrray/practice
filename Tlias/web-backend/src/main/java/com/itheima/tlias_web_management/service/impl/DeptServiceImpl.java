package com.itheima.tlias_web_management.service.impl;

import com.itheima.tlias_web_management.mapper.DeptMapper;
import com.itheima.tlias_web_management.mapper.EmpMapper;
import com.itheima.tlias_web_management.pojo.teacher.Dept;
import com.itheima.tlias_web_management.pojo.teacher.Emp;
import com.itheima.tlias_web_management.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Autowired
    private EmpMapper empMapper;

    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    @Override
    public Dept getById(Integer id) {
        return deptMapper.getById(id);
    }

    @Override
    public boolean deleteById(Integer id) {
        List<Emp> empList = empMapper.getEmpByDeptId(id);
        if (!empList.isEmpty()) {
            deptMapper.deleteById(id);
            return true;
        } else {
            return false;
        }

    }

    @Override
    public void add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept);
    }

    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}
