package com.skill9.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleNotFound(StudentNotFoundException ex) {
        return new ResponseEntity<>(new ErrorDetails(LocalDateTime.now(), ex.getMessage(), 404), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<ErrorDetails> handleInvalid(InvalidInputException ex) {
        return new ResponseEntity<>(new ErrorDetails(LocalDateTime.now(), ex.getMessage(), 400), HttpStatus.BAD_REQUEST);
    }
}