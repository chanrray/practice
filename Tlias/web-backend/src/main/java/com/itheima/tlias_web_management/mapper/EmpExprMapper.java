package com.itheima.tlias_web_management.mapper;

import com.itheima.tlias_web_management.pojo.teacher.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    void insertBatch(List<EmpExpr> empExprList);

    void deleteByEmpIds(List<Integer> empIds);

    List<EmpExpr> getByEmpId(Integer id);
}
