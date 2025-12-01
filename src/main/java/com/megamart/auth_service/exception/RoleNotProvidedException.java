package com.megamart.auth_service.exception;

public class RoleNotProvidedException extends RuntimeException{

    public RoleNotProvidedException(String message) {
        super(message);
    }
}
