package com.foxbae.ticketbookingmvc.common.exception;

public class ResourceNotFoundException extends BusinessException {
    
    public ResourceNotFoundException(String resourceName, Object resourceId) {
        super(
            ErrorCode.RESOURCE_NOT_FOUND,
            String.format(
                "%s not found with ID: %s", resourceName, resourceId)
        );
    }
}
