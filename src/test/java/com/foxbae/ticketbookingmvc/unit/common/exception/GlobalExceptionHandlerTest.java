package com.foxbae.ticketbookingmvc.unit.common.exception;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import com.foxbae.ticketbookingmvc.common.exception.BusinessException;
import com.foxbae.ticketbookingmvc.common.exception.ErrorCode;
import com.foxbae.ticketbookingmvc.common.exception.GlobalExceptionHandler;
import com.foxbae.ticketbookingmvc.common.response.ErrorResponse;

class GlobalExceptionHandlerTest {
    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    void shouldReturnNotFoundWhenUserDoesNotExist() {

        // Arrange
        BusinessException exception =
                new BusinessException(ErrorCode.USER_NOT_FOUND);

        MockHttpServletRequest request =
                new MockHttpServletRequest();

        request.setRequestURI("/api/users/10");

        // Act
        ResponseEntity<ErrorResponse> response =
                handler.handleBusinessException(exception, request);

        // Assert
        assertNotNull(response.getBody());

        ErrorResponse body = response.getBody();

        assertAll(
                () -> assertEquals(
                        HttpStatus.NOT_FOUND,
                        response.getStatusCode()
                ),
                () -> assertEquals(404, body.status()),
                () -> assertEquals(
                        "USER_NOT_FOUND",
                        body.code()
                ),
                () -> assertEquals(
                        "/api/users/10",
                        body.path()
                ),
                () -> assertNotNull(body.timestamp())
        );
    }
}
