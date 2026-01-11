package com.example.demo.error;

import com.example.demo.model.ApiError;
import com.example.demo.model.ApiResponse;
import io.jsonwebtoken.JwtException;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleUsernameNotFound(UsernameNotFoundException except) {
        ApiError error = new ApiError(except.getClass().getSimpleName(), except.getMessage());
        return new ResponseEntity<>(new ApiResponse<>(HttpStatus.NOT_FOUND, except.getMessage(), null, error), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Void>> handleUsernameNotFound(AuthenticationException except) {
        ApiError error = new ApiError(except.getClass().getSimpleName(), except.getMessage());
        return new ResponseEntity<>(new ApiResponse<>(HttpStatus.NOT_FOUND, except.getMessage(), null, error), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ApiResponse<Void>> handleJwtException(JwtException except) {
        ApiError error = new ApiError(except.getClass().getSimpleName(), except.getMessage());
        return new ResponseEntity<>(new ApiResponse<>(HttpStatus.UNAUTHORIZED, except.getMessage(), null, error), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccessDenied(AccessDeniedException except) {
        ApiError error = new ApiError(except.getClass().getSimpleName(), except.getMessage());
        return new ResponseEntity<>(new ApiResponse<>(HttpStatus.FORBIDDEN, except.getMessage(), null, error), HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGenericException(Exception except) {
        ApiError error = new ApiError(except.getClass().getSimpleName(), except.getMessage());
        return new ResponseEntity<>(new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR, except.getMessage(), null, error), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
