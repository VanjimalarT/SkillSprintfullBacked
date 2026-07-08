package com.example.demo.exception;

public class StudySessionNotFoundException extends RuntimeException{
    public StudySessionNotFoundException(String message){
        super(message);
    }

}
