package com.example.petexam.controller;

import com.example.petexam.model.ApiErrorResponse;
import com.example.petexam.exception.PetCreationException;
import com.example.petexam.exception.PetNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@Slf4j
@RestControllerAdvice
public class PetExceptionHandler {

    @ExceptionHandler(PetNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse handlePetNotFoundException(PetNotFoundException ex) {
        return ApiErrorResponse.builder()
                .responseTime(LocalDateTime.now())
                .errorMessage(ex.getMessage())
                .build();
    }

    @ExceptionHandler(PetCreationException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ApiErrorResponse handlePetCreationException(PetCreationException ex) {
        return ApiErrorResponse.builder()
                .responseTime(LocalDateTime.now())
                .errorMessage(ex.getMessage())
                .build();
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ApiErrorResponse handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        return ApiErrorResponse.builder()
                .responseTime(LocalDateTime.now())
                .errorMessage(ex.getMessage())
                .build();
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiErrorResponse handleException(Exception ex) {
        log.error("An error occurred", ex);
        return ApiErrorResponse.builder()
                .responseTime(LocalDateTime.now())
                .errorMessage("The server could not process your request")
                .build();
    }

}
