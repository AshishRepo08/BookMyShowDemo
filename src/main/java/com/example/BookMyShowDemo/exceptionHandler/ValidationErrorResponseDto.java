package com.example.BookMyShowDemo.exceptionHandler;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@ToString
public class ValidationErrorResponseDto {
    private LocalDateTime timestamp;
    private HttpStatus status;
    private String message;
    private Map<String, String> fieldErrors = new HashMap<>();

    public ValidationErrorResponseDto(MethodArgumentNotValidException ex) {
        this.timestamp = LocalDateTime.now();
        this.status = HttpStatus.NOT_FOUND;
        this.message = "Invalid User Request";
        ex.getBindingResult().getFieldErrors().forEach(error -> fieldErrors.put(error.getField(), error.getDefaultMessage()));
    }
}
