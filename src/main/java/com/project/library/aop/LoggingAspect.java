package com.project.library.aop;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("within(com.project.library.controller..*) || within(com.project.library.service..*)")
    public void applicationPackagePointcut() {
        // Pointcut for controllers and services
    }

    @Around("applicationPackagePointcut()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();

        LOGGER.info("Entering {}.{}() with arguments = {}", className, methodName,
                Arrays.toString(joinPoint.getArgs()));

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - startTime;
            LOGGER.info("Exiting {}.{}() with result = {} and timeTaken = {} ms", className, methodName,
                    result, duration);
            return result;
        } catch (Throwable throwable) {
            LOGGER.error("Exception in {}.{}() with message = {}", className, methodName,
                    throwable.getMessage(), throwable);
            throw throwable;
        }
    }

    @AfterThrowing(pointcut = "applicationPackagePointcut()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();
        LOGGER.error("AfterThrowing in {}.{}(): {}", className, methodName, ex.getMessage(), ex);
    }
}
