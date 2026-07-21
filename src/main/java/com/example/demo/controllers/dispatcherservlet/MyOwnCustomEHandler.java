package com.example.demo.controllers.dispatcherservlet;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.*;

@Component
//@Order(0) here we can set the order of the exception resolver, if we have multiple resolvers, the one with the lowest order will be called first
public class MyOwnCustomEHandler implements HandlerExceptionResolver {

    @Override
    public ModelAndView resolveException(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        try {
            if (ex instanceof MyOwnException) {
                response.getWriter().write("{ errorType: " + ex.getClass().getName() + ", errorMsg: " + ex.getMessage() + " }");
                response.setStatus(404);
            }
            // Can have many if's
            // if error is of this type, throw this error message and status code
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return new ModelAndView();
    }
}
