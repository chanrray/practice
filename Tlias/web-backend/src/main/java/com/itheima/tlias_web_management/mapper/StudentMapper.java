package com.itheima.tlias_web_management.mapper;

import com.itheima.tlias_web_management.pojo.student.Student;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentMapper {
    List<Student> getStudentByClazzId(Integer clazzId);
}
