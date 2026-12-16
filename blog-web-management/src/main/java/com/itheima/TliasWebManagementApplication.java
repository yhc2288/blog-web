package com.itheima;

import com.itheima.utils.AliyunOSSOperator;
import com.itheima.utils.AliyunOSSProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.context.annotation.Bean;

@ServletComponentScan
@SpringBootApplication//具备组件扫描功能，扫描的是启动类所在包及其子包
public class TliasWebManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(TliasWebManagementApplication.class, args);
    }

//    演示第三方bean对象
    @Bean
    public AliyunOSSOperator aliyunOSSOperator(/*省略了autowired*/AliyunOSSProperties aliyunOSSProperties){
        //依赖于AliyunOSSProperties
        return new AliyunOSSOperator(aliyunOSSProperties);
    }

}
