package com.itheima.tlias_web_management.service;

import com.itheima.tlias_web_management.pojo.teacher.Emp;
import com.itheima.tlias_web_management.pojo.teacher.EmpQueryParam;
import com.itheima.tlias_web_management.pojo.PageResult;
import com.itheima.tlias_web_management.pojo.teacher.EmpSimple;

import java.util.List;

public interface EmpService {
    PageResult<Emp> pageList(EmpQueryParam empQueryParam);

    void add(Emp emp);

    void delete(List<Integer> ids);

    Emp getById(Integer id);

    void update(Emp emp);

    List<EmpSimple> getAllEmp();
}
