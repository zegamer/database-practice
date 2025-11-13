package com.zegamer.planes.planestuff.exceptionhandling;

import lombok.Builder;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@Builder
public class AirlineException extends GlobalException {
    public AirlineException(
            String code,
            HttpStatus httpStatus,
            String message) {
        super(code, httpStatus, message);
    }

    private String code;
    private HttpStatus httpStatus;
    private String message;
}
