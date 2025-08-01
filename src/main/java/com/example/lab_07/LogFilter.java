package com.example.lab_07;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import java.io.IOException;

@WebFilter("/hello")
public class LogFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        long startTime = System.currentTimeMillis();
        System.out.println("Yêu cầu bắt đầu: " + startTime);

        chain.doFilter(request, response);

        long endTime = System.currentTimeMillis();
        System.out.println("Yêu cầu kết thúc: " + endTime + ", Thời gian xử lý: " + (endTime - startTime) + "ms");
    }
}