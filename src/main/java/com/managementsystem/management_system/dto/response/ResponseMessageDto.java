package com.managementsystem.management_system.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class ResponseMessageDto<T> {
    private String status;
    private String message;
    private List<T> data;

    public ResponseMessageDto(String status, String message) {
        this.status = status;
        this.message = message;
    }

    public ResponseMessageDto(String status, String message, List<T> data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }
}
