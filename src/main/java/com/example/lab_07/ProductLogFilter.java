package com.example.lab_07;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebFilter("/product")
public class ProductLogFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        System.out.println("[LOG] Yêu cầu đến: " + httpRequest.getRequestURI() +
                " | IP: " + httpRequest.getRemoteAddr() +
                " | Phương thức: " + httpRequest.getMethod());
        chain.doFilter(request, response);
    }
}
