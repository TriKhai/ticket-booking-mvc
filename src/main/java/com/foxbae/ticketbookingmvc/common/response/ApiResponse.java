package com.foxbae.ticketbookingmvc.common.response;

public record ApiResponse<T>(
    boolean success,
    String message,
    T data
) {
}
