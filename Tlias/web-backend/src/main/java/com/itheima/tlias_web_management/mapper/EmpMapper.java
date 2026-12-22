package com.itheima.tlias_web_management.mapper;

import com.itheima.tlias_web_management.pojo.Emp;
import com.itheima.tlias_web_management.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    List<Emp> pageList(EmpQueryParam empQueryParam);

    void insert(Emp emp);

    void deleteByIds(List<Integer> ids);

    Emp getById(Integer id);

    void updateById(Emp emp);

    List<Map<String,Object>> getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();
}
