package com.lovable.lovable.exceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ExceptionHandler {
    @org.springframework.web.bind.annotation.ExceptionHandler(ResourceNotException.class)
    public ResponseEntity<ApiError> handleResourceNotException(ResourceNotException exception){
        ApiError apiError = new ApiError("Resource name "+exception.getResourceName()+" not found with id "+exception.getResourceId(),HttpStatus.NOT_FOUND);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler (MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleInputValidation(MethodArgumentNotValidException exception){
        Map<String, String> fieldErrors= new HashMap<>();
        exception.getBindingResult().getFieldErrors().forEach(fieldError -> {
                    fieldErrors.put( fieldError.getField(),fieldError.getDefaultMessage());
        });
        ApiError apiError = new ApiError("Input validation failed",HttpStatus.BAD_REQUEST,fieldErrors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler (AuthException.class)
    public ResponseEntity<ApiError> handleAuthException(AuthException exception){
        ApiError apiError = new ApiError("Authenticated failed" +exception.getMessage(),HttpStatus.BAD_REQUEST);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }
}
