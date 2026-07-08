package com.example.demo.exception;

public class RetentionMetricNotFoundException extends RuntimeException{
    public RetentionMetricNotFoundException (String message){
        super(message);
    }
}
