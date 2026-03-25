package com.managementsystem.management_system.dto.error_response;

import java.util.List;

public class ErrorResponseMessageDto <T> {
    private String status;
    private String message;
    private List<T> error;

    public ErrorResponseMessageDto(String status, String message, List<T> error) {
        this.status = status;
        this.message = message;
        this.error = error;
    }
}
