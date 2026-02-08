package com.example.filterAndInterceptor;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class LoggingFilter2 implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    //Runs before DispatcherServlet
    //chain.doFilter() passes request forward
    //Executes again after response
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) servletRequest;

        System.out.println("FILTER 2 → Request URI: " + req.getRequestURI());
        filterChain.doFilter(servletRequest, servletResponse);
        System.out.println("FILTER 2 → Response sent");
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
