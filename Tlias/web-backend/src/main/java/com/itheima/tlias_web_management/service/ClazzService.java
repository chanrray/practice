package com.itheima.tlias_web_management.service;

import com.itheima.tlias_web_management.pojo.PageResult;
import com.itheima.tlias_web_management.pojo.student.Clazz;
import com.itheima.tlias_web_management.pojo.student.ClazzQueryParam;
import com.itheima.tlias_web_management.pojo.student.ClazzSimple;

import java.util.List;

public interface ClazzService {
    PageResult<Clazz> pageList(ClazzQueryParam clazzQueryParam);

    void add(Clazz clazz);

    ClazzSimple getById(Integer id);

    void update(ClazzSimple clazzSimple);

    boolean deleteById(Integer id);

    List<ClazzSimple> getAllClazz();
}
