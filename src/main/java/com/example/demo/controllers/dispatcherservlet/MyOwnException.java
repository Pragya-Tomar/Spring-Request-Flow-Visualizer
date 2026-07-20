package com.example.demo.controllers.dispatcherservlet;

public class MyOwnException extends Exception{

   private final String message;
   public MyOwnException(String message) {
        super(message);
        this.message = message;
   }

}