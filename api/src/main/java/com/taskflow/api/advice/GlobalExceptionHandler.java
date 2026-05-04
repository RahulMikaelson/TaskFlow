package com.taskflow.api.advice;

import com.taskflow.api.dtos.error.ErrorResponse;
import com.taskflow.api.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> resourceNotFoundExceptionHandler(ResourceNotFoundException exception){
        return new ResponseEntity<>(new ErrorResponse(exception.getErrorCode(), exception.getErrorMessage(), Instant.now()), HttpStatus.NOT_FOUND);
    }
}
