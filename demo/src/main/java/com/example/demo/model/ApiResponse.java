package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
public class ApiResponse<T> {

    private Instant timestamp;
    private int status;
    private String message;
    private T data;
    private ApiError errors;

    public ApiResponse(HttpStatus status, String message, T data, ApiError errors) {
        this.timestamp = Instant.now();
        this.status = status.value();
        this.message = message;
        this.data = data;
        this.errors = errors;
    }

}
