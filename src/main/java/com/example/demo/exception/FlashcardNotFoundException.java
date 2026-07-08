package com.example.demo.exception;


public class FlashcardNotFoundException extends RuntimeException{
    public FlashcardNotFoundException(String message){
        super(message);
    }

}
