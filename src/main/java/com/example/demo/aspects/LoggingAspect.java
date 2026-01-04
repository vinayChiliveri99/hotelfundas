package com.example.demo.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@Aspect
@Component
public class LoggingAspect {
    // This logic applies to any method annotated with @TrackTime

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    @Around("@annotation(com.example.demo.annotations.TrackTime)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        // 1. Before method execution
        long startTime = System.currentTimeMillis();
        String formattedStart = LocalDateTime.now().format(formatter);
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();

        log.info("Just Entered: {}.{}() - Execution Started at: {} ms", className, methodName, formattedStart);

        // 2. Execute the actual method
        Object result = joinPoint.proceed();

        // 3. After method execution
        long endTime = System.currentTimeMillis();
        String formattedEnd = LocalDateTime.now().format(formatter);
        long timeTaken = endTime - startTime;

        log.info("Leaving: {}.{}() - Execution Ended at: {} ms", className, methodName, formattedEnd);
        log.info("Execution Time is: {} ms", timeTaken);

        return result;
    }
}
