package com.zegamer.planes.planestuff.exceptionhandling;

import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //TODO: Implement exception handling methods here
    // As per different exception classes

//    @ExceptionHandler(AirlineException.class)
//    public ErrorResponse handleAirlineException(AirlineException ex) {
//        return new ErrorResponse(ex.getCode(), ex.getMessage());
//    }

}
