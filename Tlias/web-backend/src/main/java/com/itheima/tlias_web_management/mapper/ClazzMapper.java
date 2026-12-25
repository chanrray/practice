package com.itheima.tlias_web_management.mapper;

import com.itheima.tlias_web_management.pojo.student.Clazz;
import com.itheima.tlias_web_management.pojo.student.ClazzQueryParam;
import com.itheima.tlias_web_management.pojo.student.ClazzSimple;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {
    List<Clazz> getByFilter(ClazzQueryParam clazzQueryParam);

    void insert(Clazz clazz);

    ClazzSimple getById(Integer id);

    void updateById(ClazzSimple clazzSimple);

    void deleteById(Integer id);

    List<ClazzSimple> getAllClazz();
}
