package com.itheima.mapper;

import com.itheima.pojo.LogQueryParam;
import com.itheima.pojo.OperateLog;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface LogMapper {
    /**
     * 分页查询操作日志（支持按操作日期、类名、方法名筛选）
     */
    List<OperateLog> list(LogQueryParam logQueryParam);
}
