package com.company.fundoo_notes.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// AOP = Aspect Oriented Programming
// Cross-cutting concern: logging every service method
// WITHOUT AOP: you add log statements to every method in every service
// WITH AOP: one class handles logging for ALL services
// The business code stays clean — zero logging pollution

@Aspect    // marks this class as an Aspect
@Component // makes it a Spring bean
public class LoggingAspect {

    private static final Logger log =
            LoggerFactory.getLogger(LoggingAspect.class);

    // Pointcut: matches all methods in any class inside service.impl package
    @Pointcut("execution(* com.fundoo.notes.service.impl.*.*(..))")
    public void serviceLayer() {}

    // Pointcut: matches all controller methods
    @Pointcut("execution(* com.fundoo.notes.controller.*.*(..))")
    public void controllerLayer() {}

    // @Before: runs BEFORE the matched method
    @Before("serviceLayer()")
    public void logBefore(JoinPoint joinPoint) {
        log.info("→ Calling: {}.{}()",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName());
    }

    // @AfterReturning: runs AFTER method returns successfully
    @AfterReturning(pointcut = "serviceLayer()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        log.info("← Returned: {}.{}()",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName());
    }

    // @AfterThrowing: runs AFTER method throws an exception
    @AfterThrowing(pointcut = "serviceLayer()", throwing = "exception")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
        log.error("✗ Exception in {}.{}(): {}",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName(),
                exception.getMessage());
    }

    // @Around: wraps the method — measures execution time
    // Most powerful advice — controls whether the method even runs
    @Around("controllerLayer()")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        log.info("⟶ REQUEST: {}.{}",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName());

        Object result = joinPoint.proceed(); // actually runs the method

        long duration = System.currentTimeMillis() - startTime;
        log.info("⟵ RESPONSE: {}.{} completed in {}ms",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName(),
                duration);

        return result;
    }
}