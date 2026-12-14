package com.itheima.tlias_web_management.service;

import com.itheima.tlias_web_management.pojo.Emp;
import com.itheima.tlias_web_management.pojo.EmpQueryParam;
import com.itheima.tlias_web_management.pojo.PageResult;

import java.util.List;

public interface EmpService {
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void save(Emp emp);

    void delete(List<Integer> ids);
}
