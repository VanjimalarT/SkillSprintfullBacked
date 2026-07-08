package com.example.demo.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler{
    @ExceptionHandler(FlashcardNotFoundException.class)
    public ResponseEntity<String> handleFlashcardNotFound(FlashcardNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
    @ExceptionHandler(RetentionMetricNotFoundException.class)
    public ResponseEntity<String> handleRetentionMetricNotFoundException(RetentionMetricNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
    @ExceptionHandler(StudyDeckNotFoundException.class)
    public ResponseEntity<String> handleStudyDeckNotFoundException(StudyDeckNotFoundException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    @ExceptionHandler(StudySessionNotFoundException.class)
    public ResponseEntity<String> handleStudySessionNotFoundException(StudySessionNotFoundException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    @ExceptionHandler(SystemUserNotFoundException.class)
    public ResponseEntity<String> handleSystemUserNotFoundException(SystemUserNotFoundException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationError(MethodArgumentNotValidException e){
        Map<String,String> errors=new HashMap<>();
        e.
        getBindingResult().
        getFieldErrors().
        forEach(err -> errors.put(err.getField(),err.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
        
    }
    
}