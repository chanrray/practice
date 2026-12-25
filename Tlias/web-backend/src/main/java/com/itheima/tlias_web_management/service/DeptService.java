package com.itheima.tlias_web_management.service;

import com.itheima.tlias_web_management.pojo.teacher.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> findAll();

    Dept getById(Integer id);

    boolean deleteById(Integer id);

    void add(Dept dept);

    void update(Dept dept);
}
