package com.ai.app.service;

import com.ai.app.entity.User;
import com.ai.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User getUser(Long id){
        User user = userRepository.findById(id).orElseThrow();
        return user;
    }
}
