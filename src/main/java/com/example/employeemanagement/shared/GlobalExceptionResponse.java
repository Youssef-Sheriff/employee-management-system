package com.example.employeemanagement.shared;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
public class GlobalExceptionResponse {
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Test> handleNoResourceFoundException(NoResourceFoundException ex) {
        return new ResponseEntity<>(new Test("Custom Error"), HttpStatus.NOT_FOUND);
    }
}

@Setter
@Getter
@AllArgsConstructor
class Test {
    private String message;
}
