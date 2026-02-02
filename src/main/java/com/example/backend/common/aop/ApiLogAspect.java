package com.example.backend.common.aop;

import com.example.backend.common.util.SensitiveUtil;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.stream.Collectors;

@Aspect
@Component
public class ApiLogAspect {

    private static final Logger log = LoggerFactory.getLogger(ApiLogAspect.class);

    @Pointcut("execution(* com.example.backend..controller..*(..))")
    public void controllerPointcut() {
    }

    @Around("controllerPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        String args = Arrays.stream(joinPoint.getArgs())
                .map(SensitiveUtil::mask)
                .collect(Collectors.joining(", "));
        try {
            Object result = joinPoint.proceed();
            long cost = System.currentTimeMillis() - start;
            log.info("API {} args=[{}] cost={}ms", joinPoint.getSignature().toShortString(), args, cost);
            return result;
        } catch (Throwable ex) {
            long cost = System.currentTimeMillis() - start;
            log.error("API {} args=[{}] cost={}ms", joinPoint.getSignature().toShortString(), args, cost, ex);
            throw ex;
        }
    }
}
