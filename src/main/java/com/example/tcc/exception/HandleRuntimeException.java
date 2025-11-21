package com.example.tcc.exception;

public class HandleRuntimeException extends RuntimeException {
    public HandleRuntimeException(String message) {
        super(message);
    }

    public HandleRuntimeException(Throwable cause) {
        super(cause);
    }
}
