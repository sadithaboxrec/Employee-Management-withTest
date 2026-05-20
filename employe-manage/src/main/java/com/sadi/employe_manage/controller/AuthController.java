package com.sadi.employe_manage.controller;


import com.sadi.employe_manage.dto.RegisterRequest;
import com.sadi.employe_manage.dto.RegisterResponse;
import com.sadi.employe_manage.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerNewUser(@RequestBody RegisterRequest registerRequest){


        if (authService.hasUserWithUsername(registerRequest.getUsername())) {

            return new ResponseEntity<>(
                    "User already exists with that username",
                    HttpStatus.CONFLICT
            );
        }

        RegisterResponse registerResponse=authService.RegisterUser(registerRequest);
        return new ResponseEntity<>(registerResponse, HttpStatus.CREATED);
    }
}
