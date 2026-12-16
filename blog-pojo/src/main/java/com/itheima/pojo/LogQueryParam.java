package com.itheima.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class LogQueryParam {
    private Integer page = 1;
    private Integer pageSize = 10;

    private Integer id;
    private Integer operateUserId;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate operateTime;
    private String className;
    private String methodName;
    private String methodParams;
    private String returnValue;
    private String costTime;

}
