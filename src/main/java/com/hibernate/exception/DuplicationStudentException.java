package com.hibernate.exception;

public class DuplicationStudentException extends RuntimeException {
    public DuplicationStudentException(String message) {
        super(message);
    }
}
