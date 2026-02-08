package com.example.customannotationAOP;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@Profile("interceptor")
public class AuditInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        if (handler instanceof HandlerMethod handlerMethod) {

            boolean isAnnotated =
                    handlerMethod.getBeanType().isAnnotationPresent(MyCustomAnnotation.class)
                            || handlerMethod.getMethod().isAnnotationPresent(MyCustomAnnotation.class);

            if (isAnnotated) {
                System.out.println("Audit Interceptor logic executed");
            }
        }
        return true; // continue to controller
    }

}
