package com.itheima.tlias_web_management.mapper;

import com.itheima.tlias_web_management.pojo.teacher.Emp;
import com.itheima.tlias_web_management.pojo.teacher.EmpQueryParam;
import com.itheima.tlias_web_management.pojo.teacher.EmpSimple;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    List<Emp> getByFilter(EmpQueryParam empQueryParam);

    void insert(Emp emp);

    void deleteByIds(List<Integer> ids);

    Emp getById(Integer id);

    void updateById(Emp emp);

    List<Map<String,Object>> getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();

    List<EmpSimple> getAllEmp();

    List<Emp> getEmpByDeptId(Integer deptId);
}
