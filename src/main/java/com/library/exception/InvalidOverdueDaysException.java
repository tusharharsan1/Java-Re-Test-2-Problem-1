package com.library.exception;

public class InvalidOverdueDaysException extends RuntimeException {
    public InvalidOverdueDaysException(String message) { super(message); }
}
