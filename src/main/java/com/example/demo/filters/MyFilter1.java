package com.example.demo.filters;

import jakarta.servlet.*;

import java.io.IOException;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(1)
@Component
public class MyFilter1 implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException{
        System.out.println("Processing Request by MyFilter1");
        //If you wish to proceed to the next filter in filterChain, invoke doFilter()
        filterChain.doFilter(servletRequest, servletResponse); //Now filterChain will process the next filter in filterChain. Whatever you do before this line is line PreFilter/Preprocessing (somewhat similar to prehandle), and whatever you do after this line is like postFilter/postprocessing.
        System.out.println("Processing Response by MyFilter1");
    }

}
