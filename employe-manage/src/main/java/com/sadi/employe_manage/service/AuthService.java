package com.sadi.employe_manage.service;

import com.sadi.employe_manage.dto.RegisterRequest;
import com.sadi.employe_manage.dto.RegisterResponse;
import com.sadi.employe_manage.model.User;
import com.sadi.employe_manage.enums.Role;
import com.sadi.employe_manage.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public RegisterResponse RegisterUser(RegisterRequest registerRequest) {

        User user = User.builder()
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(registerRequest.getRole())
                .build();


        User userSaved= userRepo.save(user);

        return RegisterResponse.builder()
                .id(userSaved.getId())
                .username(userSaved.getUsername())
                .role(userSaved.getRole().name())
                .createdAt(userSaved.getCreatedAt())
                .build();
    }

    public boolean hasUserWithUsername(String username) {
        return userRepo.findByUsername(username).isPresent();
    }

}
