package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.web.servlet.HandlerExceptionResolver;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

       //How to figure out which implementation of HandlerExceptionResolver are a part of the list when Dispatcher Servlet is bootstrapper or created
	   ApplicationContext ctx = SpringApplication.run(DemoApplication.class, args);
	   for (String bean: ctx.getBeanDefinitionNames()) {
		   Object obj = ctx.getBean(bean);
		   if(obj instanceof HandlerExceptionResolver){
			   System.out.println("Found HandlerExceptionResolver: " + obj.getClass().getName());
		   }
	   }

	}

}
