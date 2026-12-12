package com.flowershop.authservice.exceptions;

import com.flowershop.authservice.exceptions.constrains.ApiErrorMessage;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String email) {
        super(ApiErrorMessage.EMAIL_ALREADY_REGISTERED.getMessage(email));
    }
}
