package com.itheima.mapper;

import com.itheima.pojo.LogQueryParam;
import com.itheima.pojo.OperateLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LogMapper {
    @Select("select o.id, o.operate_user_id, o.operate_time, o.class_name, o.method_name, o.method_params, o.return_value, o.cost_time, o.operate_user_name from operate_log o")
    List<OperateLog> list(LogQueryParam logQueryParam);
}
