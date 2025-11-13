package com.zegamer.planes.planestuff.exceptionhandling.errordata;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum AirlineErrorData {
    AIRLINE_NOT_FOUND(
            "AIRLINE_NOT_FOUND",
            HttpStatus.NOT_FOUND,
            "Airline not found"),
    AIRLINE_ALREADY_EXISTS(
            "AIRLINE_ALREADY_EXISTS",
            HttpStatus.BAD_REQUEST,
            "Airline already exists"),
    INVALID_AIRLINE_DATA(
            "INVALID_AIRLINE_DATA",
            HttpStatus.BAD_REQUEST,
            "Invalid airline data provided");

    private final String code;
    private final HttpStatus httpStatus;
    private final String message;
}
