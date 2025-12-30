package com.karan.demo.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public String HandleUserNotFoundException(UserNotFoundException exception){
        return exception.getMessage();
    }
    @ExceptionHandler(InvalidRequestException.class)
    public String HandleInvalidRequest(InvalidRequestException exception){
        return exception.getMessage();
    }
    @ExceptionHandler(Exception.class)
    public String GeneralException(Exception exception){
        return "Unexpected error occur!!" + exception.getMessage();
    }
}
