package com.example.BookMyShowDemo.exceptionHandler;

import ch.qos.logback.classic.Logger;
import com.example.BookMyShowDemo.customExceptions.UserNotFoundException;
import lombok.extern.log4j.Log4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public String handlerUserNotFoundException(UserNotFoundException ex) {
        System.out.println(ex.getCause());
        return ex.getMessage();
    }
}
