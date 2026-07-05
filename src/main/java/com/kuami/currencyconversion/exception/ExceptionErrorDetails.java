package com.kuami.currencyconversion.exception;

import java.time.LocalDateTime;

public class ExceptionErrorDetails {

    private LocalDateTime timestamp;
    private String message;
    private String details;

    public ExceptionErrorDetails(LocalDateTime timestamp, String message, String details) {
        this.timestamp = timestamp;
        this.message = message;
        this.details = details;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public String getMessage() { return message; }
    public String getDetails() { return details; }
}
