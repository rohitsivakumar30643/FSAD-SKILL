package com.skill9.exception;
import java.time.LocalDateTime;
public class ErrorDetails {
    public LocalDateTime timestamp;
    public String message;
    public int statusCode;
    public ErrorDetails(LocalDateTime timestamp, String message, int statusCode) {
        this.timestamp = timestamp; this.message = message; this.statusCode = statusCode;
    }
}