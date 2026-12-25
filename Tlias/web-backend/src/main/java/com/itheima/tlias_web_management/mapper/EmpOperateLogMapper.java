package com.itheima.tlias_web_management.mapper;

import com.itheima.tlias_web_management.pojo.teacher.EmpOperateLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EmpOperateLogMapper {
    @Insert("INSERT INTO emp_operate_log(operate_time, info) VALUES (#{operateTime}, #{info})")
    void insert(EmpOperateLog empOperateLog);
}
