package com.example.ecommerce.exception;

import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice(basePackages = "com.example.ecommerce.controller")
public class GlobalExceptionHandler {

    /*
     * 404 NOT FOUND
     */
    @ExceptionHandler(
            ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse>
    handleResourceNotFound(
            ResourceNotFoundException ex) {

        log.error(
                "Resource not found: {}",
                ex.getMessage());

        ErrorResponse error =
                ErrorResponse.builder()
                        .success(false)
                        .message(ex.getMessage())
                        .errorCode("RESOURCE_NOT_FOUND")
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(error);
    }

    /*
     * 400 BUSINESS ERROR
     */
    @ExceptionHandler(
            BusinessException.class)
    public ResponseEntity<ErrorResponse>
    handleBusinessException(
            BusinessException ex) {

        log.error(
                "Business exception: {}",
                ex.getMessage());

        ErrorResponse error =
                ErrorResponse.builder()
                        .success(false)
                        .message(ex.getMessage())
                        .errorCode("BUSINESS_ERROR")
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity
                .badRequest()
                .body(error);
    }

    /*
     * VALIDATION ERROR
     */
    @ExceptionHandler(
            MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse>
    handleValidationException(
            MethodArgumentNotValidException ex) {

        log.error(
                "Validation failed");

        Map<String, String> errors =
                new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->

                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        ErrorResponse response =
                ErrorResponse.builder()
                        .success(false)
                        .message("Validation Failed")
                        .errorCode("VALIDATION_ERROR")
                        .timestamp(LocalDateTime.now())
                        .errors(errors)
                        .build();

        return ResponseEntity
                .badRequest()
                .body(response);
    }

    /*
     * 500 INTERNAL ERROR
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse>
    handleException(
            Exception ex) {

        log.error(
                "Unexpected exception occurred",
                ex);

        ErrorResponse error =
                ErrorResponse.builder()
                        .success(false)
                        .message("Something went wrong")
                        .errorCode("INTERNAL_ERROR")
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity
                .status(
                        HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
    }
}