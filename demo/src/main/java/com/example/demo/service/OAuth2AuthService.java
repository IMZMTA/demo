package com.example.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.demo.dto.login.LoginResponseDto;
import org.springframework.security.oauth2.core.user.OAuth2User;

@Service
@RequiredArgsConstructor
public class OAuth2AuthService {

    private final AuthService authService;

    public LoginResponseDto process(OAuth2User user, String registrationId) {
        return authService.handleOAuth2Request(user, registrationId);
    }
}

