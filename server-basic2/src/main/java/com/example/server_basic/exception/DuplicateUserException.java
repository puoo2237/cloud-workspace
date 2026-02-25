package com.example.server_basic.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class DuplicateUserException extends RuntimeException {
    public DuplicateUserException(String msg) {
        super(msg);
    }
}
