package com.managementsystem.management_system.exception;

public class InternalServerError extends RuntimeException {

    public static final long serialVersionUID = 1L;

    public InternalServerError(String message) {
        super(message);
    }
}
