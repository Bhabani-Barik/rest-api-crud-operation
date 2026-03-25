package com.managementsystem.management_system.exception;

public class AgentIDIsNullException extends RuntimeException {
    public static final long serialVersionUID = 1L;

    public AgentIDIsNullException(String message) {
        super(message);
    }
}
