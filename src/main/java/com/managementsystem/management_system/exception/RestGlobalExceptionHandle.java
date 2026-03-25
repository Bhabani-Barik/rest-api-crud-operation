package com.managementsystem.management_system.exception;

import com.managementsystem.management_system.dto.error_response.ErrorResponseMessageDto;
import com.managementsystem.management_system.utility.common.ResponseStatus;
import org.aspectj.weaver.loadtime.Agent;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestControllerAdvice
public class RestGlobalExceptionHandle {

    @ExceptionHandler(AgentNotFoundException.class)
    public ResponseEntity<ErrorResponseMessageDto<?>> agentNotFoundException(AgentNotFoundException ex) {
        List<String> list = new ArrayList<>();
        list.add("Error: AgentNotFoundException");
        list.add("Error Message: " + ex.getLocalizedMessage());
        list.add("Timestamp: " + new Date(System.currentTimeMillis()));

        ErrorResponseMessageDto<String> error = new ErrorResponseMessageDto<>(ResponseStatus.FAILED.getValue(),
                "Agent details not found", list);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(InternalServerError.class)
    public ResponseEntity<ErrorResponseMessageDto<?>> internalServerError(InternalServerError e) {
        List<String> list = new ArrayList<>();
        list.add("Error: Internal Server Error");
        list.add("Error Message: " + e.getLocalizedMessage());
        list.add("Timestamp: " + new Date(System.currentTimeMillis()));

        ErrorResponseMessageDto<String> error = new ErrorResponseMessageDto<>(ResponseStatus.FAILED.getValue(),
                "Internal Server Error", list);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler(AgentIDIsNullException.class)
    public ResponseEntity<ErrorResponseMessageDto<?>> internalServerError(AgentIDIsNullException e) {
        List<String> list = new ArrayList<>();
        list.add("Error: Internal Server Error");
        list.add("Error Message: " + e.getLocalizedMessage());
        list.add("Timestamp: " + new Date(System.currentTimeMillis()));

        ErrorResponseMessageDto<String> error = new ErrorResponseMessageDto<>(ResponseStatus.FAILED.getValue(),
                "Agent ID is Null.", list);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
