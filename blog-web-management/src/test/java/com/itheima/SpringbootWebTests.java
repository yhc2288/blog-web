package com.itheima;

import com.google.gson.Gson;
import com.itheima.utils.AliyunOSSOperator;
import org.aspectj.util.FileUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.io.File;

@SpringBootTest   // ← 关键：启动 Spring 容器
public class SpringbootWebTests {
    @Autowired
    private ApplicationContext applicationContext;//IOC容器
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @Autowired
    private Gson gson;

    //默认bean是单例的，默认单例的bean是项目启动时创建，后面使用时直接从容器中获取
    @Test
    public void testScrope(){
        for(int i=0;i<1000;i++){
            Object deptController=applicationContext.getBean("deptController");
            System.out.println(deptController);
        }
    }
//    测试AliyunOSSOperator
    @Test
    public void testUpload() throws Exception {
        File file=new File("C:\\Users\\23909\\Pictures\\QQ20260727-224250.png");
        String url=aliyunOSSOperator.upload(FileUtil.readAsByteArray(file),"QQ20260727-224250.png");
        System.out.println(url);

    }

//    测试Json
    @Test
    public void testJson(){
        System.out.println(gson.toJson("hello world"));
    }


}
