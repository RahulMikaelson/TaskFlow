package com.taskflow.api.advice;

import com.taskflow.api.dtos.error.ErrorResponse;
import com.taskflow.api.exceptions.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> resourceNotFoundExceptionHandler(ResourceNotFoundException exception, HttpServletRequest request){
        return new ResponseEntity<>(new ErrorResponse(exception.getTitle(), 404, exception.getMessage(), request.getRequestURI()), HttpStatus.NOT_FOUND);
    }
}
