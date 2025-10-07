package com.ourwhisp.ourwhisp_backend.exception;

import org.springframework.http.HttpStatus;

public class InvalidException extends RuntimeException {
    private final HttpStatus status;

    public InvalidException(String message) {
        super(message);
        this.status = HttpStatus.BAD_REQUEST;
    }

    public InvalidException(String message, Throwable cause) {
        super(message, cause);
        this.status = HttpStatus.BAD_REQUEST;
    }

    public InvalidException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
