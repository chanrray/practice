package com.itheima.tlias_web_management.service.impl;

import com.itheima.tlias_web_management.mapper.EmpOperateLogMapper;
import com.itheima.tlias_web_management.pojo.teacher.EmpOperateLog;
import com.itheima.tlias_web_management.service.EmpOperateLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmpOperateLogServiceImpl implements EmpOperateLogService {
    @Autowired
    private EmpOperateLogMapper empOperateLogMapper;

    @Transactional(propagation = Propagation.REQUIRES_NEW)//在新事务中运行
    @Override
    public void insert(EmpOperateLog empOperateLog) {
        empOperateLogMapper.insert(empOperateLog);
    }
}
