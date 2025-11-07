package com.Napat.temp.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.jpa.JpaSystemException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();
            errors.put("message",fieldName + ": " + errorMessage);
        });

        return ResponseEntity.badRequest().body(errors);
    }
        @ExceptionHandler(ResponseStatusException.class)
        public ResponseEntity<Map<String, String>> handleValidationExceptions(ResponseStatusException ex) {
            
            Map<String, String> errors = new HashMap<>();
            errors.put("message", ex.getReason());
            return ResponseEntity.status(ex.getStatusCode()).body(errors);
        }
        // JpaSystemException
        @ExceptionHandler(JpaSystemException.class)
        public ResponseEntity<Map<String, String>> handleValidationExceptions(JpaSystemException ex) {
            
            Map<String, String> errors = new HashMap<>();
            errors.put("message", "Database error: " + ex.getMessage());
            return ResponseEntity.badRequest().body(errors);
        }

        @ExceptionHandler(DataIntegrityViolationException.class)
        public ResponseEntity<Map<String, String>> handleValidationExceptions(DataIntegrityViolationException ex) {

            Map<String, String> errors = new HashMap<>();
            errors.put("message", "Email already exit 2");
            return ResponseEntity.badRequest().body(errors);
        }

}
