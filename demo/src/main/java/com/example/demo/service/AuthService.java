package com.example.demo.service;

import com.example.demo.dto.login.LoginRequestDto;
import com.example.demo.dto.login.LoginResponseDto;
import com.example.demo.dto.signup.SignupRequestDto;
import com.example.demo.dto.signup.SignupResponseDto;
import com.example.demo.entity.User;
import com.example.demo.model.enums.AuthProvideType;
import com.example.demo.repository.UserRepository;
import com.example.demo.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword()));

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(token,user.getId());
    }

    public User signupInternal(SignupRequestDto signupRequestDto, AuthProvideType authProvideType, String authProviderId) {
        if (userRepository.findByUsername(signupRequestDto.getUsername()).isPresent()) {
            throw new RuntimeException("User already exists with username: " + signupRequestDto.getUsername());
        }
        User newUser = User.builder()
                .username(signupRequestDto.getUsername())
                .providerId(authProviderId)
                .providerType(authProvideType)
                .build();

        if(authProvideType == AuthProvideType.EMAIL){
            newUser.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        }

        return userRepository.save(newUser);
    }

    public SignupResponseDto signup(SignupRequestDto signupRequestDto) {
        User savedUser = signupInternal(signupRequestDto, AuthProvideType.EMAIL,null);
        return new SignupResponseDto(savedUser.getId(), savedUser.getUsername());
    }

    public LoginResponseDto handleOAuth2Request(OAuth2User oAuth2User, String registrationId) {

        AuthProvideType authProvideType = authUtil.getProviderTypeFromRegistrationId(registrationId);
        String authProviderId = authUtil.getProviderIdFromAuth2User(oAuth2User, registrationId);

        // 1. Check if we already have this specific Social ID
        User user = userRepository.findByProviderIdAndProviderType(authProviderId, authProvideType).orElse(null);

        if (user != null) {
            return new LoginResponseDto(authUtil.generateAccessToken(user), user.getId());
        }

        // 2. No social ID found, check by email
        String email = oAuth2User.getAttribute("email");
        User emailUser = userRepository.findByUsername(email).orElse(null);

        if (emailUser != null) {
            // LINKING LOGIC: If user exists, link this social provider to the existing account
            emailUser.setProviderId(authProviderId);
            emailUser.setProviderType(authProvideType);
            userRepository.save(emailUser);
            return new LoginResponseDto(authUtil.generateAccessToken(emailUser), emailUser.getId());
        }

        // 3. New user entirely
        String username = authUtil.determineUsernameFromOAuth2User(oAuth2User, registrationId, authProviderId);
        User newUser = signupInternal(new SignupRequestDto(username, null), authProvideType, authProviderId);
        return new LoginResponseDto(authUtil.generateAccessToken(newUser), newUser.getId());
    }

//    public LoginResponseDto handleOAuth2Request(OAuth2User oAuth2User, String registrationId) {
//
//        AuthProvideType authProvideType = authUtil.getProviderTypeFromRegistrationId(registrationId);
//        String authProviderId = authUtil.getProviderIdFromAuth2User(oAuth2User, registrationId);
//
//        User user = userRepository.findByProviderIdAndProviderType(authProviderId,authProvideType).orElse(null);
//        String email = oAuth2User.getAttribute("email");
//        User emailUser = userRepository.findByUsername(email).orElse(null);
//
//        if(user == null && emailUser == null){
//            String username = authUtil.determineUsernameFromOAuth2User(oAuth2User,registrationId,authProviderId);
//            user = signupInternal(new SignupRequestDto(username,null),authProvideType,authProviderId);
//        }else if( user != null){
//            if(email != null && !email.isBlank() && !email.equals(user.getUsername())){
//                user.setUsername(email);
//                userRepository.save(user);
//            }
//        }
//        else{
//            throw new BadCredentialsException("This email is already registered with provider " + emailUser.getProviderType());
//        }
//        return new LoginResponseDto(authUtil.generateAccessToken(user),user.getId());
//    }

}
