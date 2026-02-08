package com.example.customannotationAOP;


import jakarta.annotation.PostConstruct;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

//Create Aspect (this replaces interceptor)
/*
@within(AuditRequired) → class-level annotation
@annotation(AuditRequired) → method-level annotation
*/

@Aspect
@Component
public class AuditAspect {

    @Before("@within(MyCustomAnnotation) || @annotation(MyCustomAnnotation)")
    public void beforeAudit(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();

        System.out.println(
                "Audit logic before method: " + className + "." + methodName
        );
    }

    @PostConstruct
    public void init() {
        System.out.println("✅ AOP Aspect Loaded");
    }

}


