package com.shivamsrivastav.designpatterns.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Aspect to log execution time of service methods.
 * <p>
 * <b>Why this pattern?</b>
 * This demonstrates the <b>Proxy Pattern</b> using Spring AOP.
 * The Aspect acts as a dynamic proxy that wraps the actual bean execution,
 * allowing us to add behavior (logging) without modifying the actual code.
 * This is a classic example of "Cross-Cutting Concerns".
 * </p>
 *
 * @author Shivam Srivastav
 */
@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Around("execution(* com.shivamsrivastav.designpatterns.behavioral..*(..)) || " +
            "execution(* com.shivamsrivastav.designpatterns.structural.facade..*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object proceed = joinPoint.proceed();

        long executionTime = System.currentTimeMillis() - start;

        logger.info("[AOP Proxy] Executed {} in {} ms", joinPoint.getSignature(), executionTime);

        return proceed;
    }
}
