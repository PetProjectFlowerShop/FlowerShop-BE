package com.flowershop.authservice.exceptions.constrains;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ApiErrorMessage {
    USER_NOT_FOUND_BY_EMAIL("User with email: %s not found"),
    EMAIL_ALREADY_REGISTERED("Email '%s' is already registered"),
    INVALID_PASSWORD("Invalid password for user: %s"),
    INVALID_CREDENTIALS("Invalid email or password"),
    TOO_MANY_LOGIN_ATTEMPTS("Too many login attempts. Please try again later.");
    private final String message;
    public String getMessage(Object... args){
        return String.format(message,args);
    }
}
