package com.ai.app.controller;

import com.ai.app.dto.user.UserResponseDto;
import com.ai.app.entity.User;
import com.ai.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUser(@PathVariable Long id){
        User user = userService.getUser(id);
        System.out.println(user);
        UserResponseDto userResponseDto = new UserResponseDto(user.getId(),user.getUsername(),user.getRole());
        return ResponseEntity.ok(userResponseDto);
    }
}
