package com.foxbae.ticketbookingmvc.common.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred"), // 500
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "Invalid request"),                              // 400
    
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "Resource not found"),
    
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "User not found"),                                  // 404
    USER_ALREADY_EXISTS(HttpStatus.CONFLICT, "User already extists"),                        // 409
    INVALID_CREDENTIALS(HttpStatus.UNAUTHORIZED, "Invalid username or password");            // 401

    private final HttpStatus status;
    private final String message;
}
