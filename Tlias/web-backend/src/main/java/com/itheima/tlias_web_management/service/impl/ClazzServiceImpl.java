package com.itheima.tlias_web_management.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.tlias_web_management.mapper.ClazzMapper;
import com.itheima.tlias_web_management.mapper.StudentMapper;
import com.itheima.tlias_web_management.pojo.PageResult;
import com.itheima.tlias_web_management.pojo.student.Clazz;
import com.itheima.tlias_web_management.pojo.student.ClazzQueryParam;
import com.itheima.tlias_web_management.pojo.student.ClazzSimple;
import com.itheima.tlias_web_management.pojo.student.Student;
import com.itheima.tlias_web_management.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult<Clazz> pageList(ClazzQueryParam clazzQueryParam) {
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        List<Clazz> clazzList = clazzMapper.getByFilter(clazzQueryParam);
        LocalDate today = LocalDate.now();
        for (Clazz clazz : clazzList) {
            LocalDate begin = clazz.getBeginDate();
            LocalDate end = clazz.getEndDate();

            if (begin != null && today.isBefore(begin)) {
                clazz.setStatus("未开班");
            } else if (end != null && today.isAfter(end)) {
                clazz.setStatus("已结课");
            } else {
                clazz.setStatus("已开班");
            }
        }
        Page<Clazz> p = (Page<Clazz>) clazzList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    @Override
    public void add(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }

    @Override
    public ClazzSimple getById(Integer id) {
        ClazzSimple clazzSimple = clazzMapper.getById(id);
        return clazzSimple;
    }

    @Override
    public void update(ClazzSimple clazzSimple) {
        clazzSimple.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateById(clazzSimple);
    }

    @Override
    public boolean deleteById(Integer id) {
        List<Student> studentList = studentMapper.getStudentByClazzId(id);
        if (studentList.isEmpty()) {
            clazzMapper.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public List<ClazzSimple> getAllClazz() {
        List<ClazzSimple> clazzSimpleList = clazzMapper.getAllClazz();
        return clazzSimpleList;
    }
}
