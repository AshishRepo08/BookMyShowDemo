package com.example.BookMyShowDemo.exceptionHandler;

import ch.qos.logback.classic.Logger;
import com.example.BookMyShowDemo.customExceptions.MovieNotFoundException;
import com.example.BookMyShowDemo.customExceptions.UserNotFoundException;
import lombok.extern.log4j.Log4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handlerUserNotFoundException(UserNotFoundException ex, HttpRequest request) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                LocalDateTime.now(), HttpStatus.NOT_FOUND, ex.getMessage(), ex.getMessage() ,request.getURI().toString()
        );

        return new ResponseEntity(errorResponseDto, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MovieNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleMovieNotFoundException(MovieNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                LocalDateTime.now(), HttpStatus.NOT_FOUND, ex.getMessage(), ex.getMessage() ,"Hello"
        );

        return new ResponseEntity(errorResponseDto, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        ValidationErrorResponseDto validationErrorResponseDto = new ValidationErrorResponseDto(ex);

        return new ResponseEntity<>(validationErrorResponseDto, HttpStatus.NOT_FOUND);
    }
}

//private LocalDateTime timestamp;
//private HttpStatus status;
//private String error;
//private String message;
//private Map<String, String> fieldErrors;
