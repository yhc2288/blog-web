package com.itheima.aop;

import com.itheima.mapper.OperateLogMapper;
import com.itheima.pojo.OperateLog;
import com.itheima.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class OperationLogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;

    // 匹配带有 @Log 注解的方法
    @Around("@annotation(com.itheima.anno.Log)")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        // 1. 记录开始时间
        long startTime = System.currentTimeMillis();
        
        // 2. 执行目标方法
        Object result = joinPoint.proceed();
        
        // 3. 计算耗时
        long costTime = System.currentTimeMillis() - startTime;
        
        // 4. 构建日志对象
        OperateLog operateLog = new OperateLog();
        // TODO: 从 ThreadLocal 或 SecurityContext 中获取当前登录人ID，这里暂时写死或留空
        operateLog.setOperateUserId(getCurrentUserId()); //自己实现：获取当前登录的id
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setClassName(joinPoint.getTarget().getClass().getName());
        operateLog.setMethodName(joinPoint.getSignature().getName());
        operateLog.setMethodParams(Arrays.toString(joinPoint.getArgs()));
        operateLog.setReturnValue(result != null ? result.toString() : "void");
        operateLog.setCostTime(costTime);

        log.info("记录操作日志:{}",operateLog);

        // 5. 保存日志到数据库
        try {
            operateLogMapper.insert(operateLog);
        } catch (Exception e) {
            // 记录日志入库失败不应影响主业务流程
            log.error("操作日志保存失败", e);
        }
        
        return result;
    }

    /**
     * 获取当前操作人ID的辅助方法
     * 实际项目中通常通过 ThreadLocal 获取（例如在拦截器/过滤器中解析JWT后存入ThreadLocal）
     */
    private Integer getCurrentUserId() {
        return CurrentHolder.getCurrentId();

    }
}