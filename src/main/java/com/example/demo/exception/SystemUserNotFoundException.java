package com.example.demo.exception;

public class SystemUserNotFoundException extends RuntimeException{
    public SystemUserNotFoundException(String message){
        super(message);
    }


}
