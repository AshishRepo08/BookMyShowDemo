package com.example.BookMyShowDemo.exceptionHandler;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class ErrorResponseDto {
    private LocalDateTime timeStamp;
    private HttpStatus statusCode;
    private String error;
    private String message;
    private String path;
}
