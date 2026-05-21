package com.example.b5.exception;

public class HighRiskException extends RuntimeException {
    public HighRiskException(String message) {
        super(message);
    }
}