package com.microservice.auth.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AuthAop {

    @Around("execution(* com.microservice.auth.controller.AuthController.*(..))")
    public Object printExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("calling auth function");
        long startTime=System.currentTimeMillis();
        Object result=joinPoint.proceed();
        long endTime=System.currentTimeMillis();
        System.out.println("Execution time for auth function is ="+(endTime-startTime)+" milli second");
        return result;
    }
}
