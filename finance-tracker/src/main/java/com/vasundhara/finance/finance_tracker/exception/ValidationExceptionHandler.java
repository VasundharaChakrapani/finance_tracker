package com.vasundhara.finance.finance_tracker.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice // 1. Makes this class global for all controllers
public class ValidationExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class) // 2. Catches validation failures
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>(); // 3. To store field: error message

        // 4. Go through all validation errors and add them to the map
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        // 5. Return a 400 Bad Request with the error messages
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
}
