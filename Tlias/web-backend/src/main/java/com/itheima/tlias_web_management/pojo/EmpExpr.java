package com.itheima.tlias_web_management.pojo;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmpExpr {
    private Integer id;
    private Integer empId;
    private LocalDate beginDate;
    private LocalDate endDate;
    private String company;
    private String job;
}
