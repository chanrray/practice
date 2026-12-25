package com.itheima.tlias_web_management.service;

import com.itheima.tlias_web_management.pojo.report.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();
}
