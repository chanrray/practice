package com.itheima.tlias_web_management.pojo.teacher;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpOperateLog {
    private Integer id;
    private LocalDateTime operateTime;
    private String info;
}
