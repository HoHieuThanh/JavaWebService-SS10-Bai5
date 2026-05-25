package com.ex.bai5.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class SystemMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* com.ex.bai5.service.*.*(..))",
            throwing = "e"
    )
    public void logError(JoinPoint joinPoint, Exception e) {

        String className =
                joinPoint.getSignature().getDeclaringTypeName();

        String methodName =
                joinPoint.getSignature().getName();

        String requestId = MDC.get("requestId");

        log.error(
                "[{}] - [{}.{}] - Error: {}",
                requestId,
                className,
                methodName,
                e.getMessage()
        );
    }
}
