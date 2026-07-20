package com.example.demo.controllers.dispatcherservlet;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;

import java.io.*;

@Component
public class MyOwnCustomHandler implements HandlerExceptionResolver {

    @Override
    public ModelAndView resolveException(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        try {
            response.getWriter().write("{ errorType: " + ex.getClass().getName() + ", errorMsg: " + ex.getMessage() + " }");
            response.setStatus(404);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
