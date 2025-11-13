package com.zegamer.planes.planestuff.exceptionhandling;

import org.springframework.http.HttpStatus;

public class GlobalException extends RuntimeException {
    public GlobalException(
            String code,
            HttpStatus httpStatus,
            String message) {
        super(message);
    }
}
