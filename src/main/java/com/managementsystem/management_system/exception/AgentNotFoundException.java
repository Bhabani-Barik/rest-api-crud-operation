package com.managementsystem.management_system.exception;

public class AgentNotFoundException extends RuntimeException {
    public static final long serialVersionUID = 1L;

    public AgentNotFoundException(String message) {
        super(message);
    }
}
