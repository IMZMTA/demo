package com.ai.app.service;

import com.ai.app.dto.login.LoginRequestDto;
import com.ai.app.dto.login.LoginResponseDto;
import com.ai.app.entity.User;
import com.ai.app.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthUtil authUtil;
    private final AuthenticationManager authenticationManager;

    public LoginResponseDto login(LoginRequestDto loginRequestDto){

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.username(),loginRequestDto.password()));

        User user = (User) authentication.getPrincipal();
        String token = authUtil.generateTokenFromAuth(user);

        return new LoginResponseDto(user.getId(),token);
    }
}
