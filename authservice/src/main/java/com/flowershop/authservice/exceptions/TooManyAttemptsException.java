package com.flowershop.authservice.exceptions;

import com.flowershop.authservice.exceptions.constrains.ApiErrorMessage;

public class TooManyAttemptsException extends RuntimeException {

    public TooManyAttemptsException() {
        super(ApiErrorMessage.TOO_MANY_LOGIN_ATTEMPTS.getMessage());
    }
}
