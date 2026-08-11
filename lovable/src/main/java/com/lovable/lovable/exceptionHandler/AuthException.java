package com.lovable.lovable.exceptionHandler;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthException extends RuntimeException{
    private String message;

    public AuthException(String message) {
        this.message = message;
    }
}
