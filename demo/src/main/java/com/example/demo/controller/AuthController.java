package com.example.demo.controller;

import com.example.demo.dto.login.LoginRequestDto;
import com.example.demo.dto.login.LoginResponseDto;
import com.example.demo.dto.signup.SignupRequestDto;
import com.example.demo.dto.signup.SignupResponseDto;
import com.example.demo.service.AuthService;
import com.example.demo.model.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDto>> login(@RequestBody LoginRequestDto loginRequestDto){
        LoginResponseDto loginResponseDto = authService.login(loginRequestDto);
        return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK,"Api Response Successful",loginResponseDto,null));
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<SignupResponseDto>> signup(@RequestBody SignupRequestDto signupRequestDto){
        SignupResponseDto signupResponseDto = authService.signup(signupRequestDto);
        return ResponseEntity.ok(new ApiResponse<>(HttpStatus.ACCEPTED,"Api Response Successful",signupResponseDto,null));
    }
}
