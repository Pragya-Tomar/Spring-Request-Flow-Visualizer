package com.example.demo.controllers.dispatcherservlet;

import java.io.IOException;

import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestHandler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MyCustomHandler {

    public void func(HttpServletRequest request, HttpServletResponse response) throws IOException, MyOwnException {
        if (request.getParameter("token") == null)
               // throw new MyOwnException("Please pass a token!");
                throw new HttpMessageNotReadableException("Please pass a token!", null);
        response.getWriter().write("Handled by custom guys!");
    }
}