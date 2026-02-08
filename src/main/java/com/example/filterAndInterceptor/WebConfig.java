package com.example.filterAndInterceptor;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final LoggingInterceptor loggingInterceptor;

    private final LoggingInterceptor2 loggingInterceptor2;


    public WebConfig(LoggingInterceptor loggingInterceptor,
                     LoggingInterceptor2 loggingInterceptor2) {
        this.loggingInterceptor = loggingInterceptor;
        this.loggingInterceptor2 = loggingInterceptor2;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loggingInterceptor)
                .addPathPatterns("/api/**");

        registry.addInterceptor(loggingInterceptor2)
                .addPathPatterns("/api/**");
    }
}