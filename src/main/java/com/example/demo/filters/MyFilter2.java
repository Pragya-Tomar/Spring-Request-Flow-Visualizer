package com.example.demo.filters;

import jakarta.servlet.*;

import java.io.IOException;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(2)
@Component
public class MyFilter2 implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException{
        System.out.println("Processing Request by MyFilter2");
        //If you wish to proceed to the next filter in filterChain, invoke doFilter()
        filterChain.doFilter(servletRequest, servletResponse); //Now filterChain will process the next filter in filterChain
        System.out.println("Processing Response by MyFilter2");
    }

}