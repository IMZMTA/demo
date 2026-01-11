package com.example.demo.util;

import com.example.demo.dto.login.LoginResponseDto;
import com.example.demo.model.ApiResponse;
import com.example.demo.service.AuthService;
import com.example.demo.service.OAuth2AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {

    private final OAuth2AuthService oAuth2AuthService;
    private final ObjectMapper objectMapper;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        if (authentication instanceof OAuth2AuthenticationToken token) {
            // 1. Identify the Provider (google, github, etc.)
            String registrationId = token.getAuthorizedClientRegistrationId();

            // 2. Get User Attributes
            OAuth2User oAuth2User = token.getPrincipal();

            LoginResponseDto loginResponseDto = oAuth2AuthService.process(oAuth2User, registrationId);
            ResponseEntity<ApiResponse<LoginResponseDto>> responseDto = ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK,"Api Response Successful",loginResponseDto,null));

            response.setStatus(responseDto.getStatusCode().value());
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.getWriter().write(objectMapper.writeValueAsString(responseDto));
        }

    }

}
