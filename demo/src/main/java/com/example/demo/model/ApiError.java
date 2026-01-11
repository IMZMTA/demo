package com.example.demo.model;

import lombok.Getter;

@Getter
public class ApiError {
    private String error;
    private String details;

    public ApiError(String error, String details) {
        this.error = error;
        this.details = details;
    }

}