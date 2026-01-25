package com.login.authenticator.exception;

import lombok.Getter;

@Getter
public class UserException extends RuntimeException{
    public enum Type {
        NOT_FOUND,
        EMAIL_IN_USE,
        INVALID_PASSWORD,
        INVALID_CREDENTIALS,
    }

    private final Type type;

    public UserException(String message, Type type) {
        super(message);
        this.type = type;
    }

}