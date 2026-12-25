package com.itheima.tlias_web_management.pojo.teacher;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmpExpr {
    private Integer id;
    private Integer empId;
    private String company;
    private String job;
    //PGSQL Reserved Word:begin & end
    private LocalDate beginDate;
    private LocalDate endDate;
}
