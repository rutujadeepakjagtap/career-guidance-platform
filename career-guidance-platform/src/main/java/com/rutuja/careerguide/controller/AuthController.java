package com.rutuja.careerguide.controller;

import com.rutuja.careerguide.dto.request.UserLoginRequest;
import com.rutuja.careerguide.dto.request.UserRegistrationRequest;
import com.rutuja.careerguide.dto.response.UserResponse;
import com.rutuja.careerguide.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
            @Valid @RequestBody UserRegistrationRequest request) {

        UserResponse response = userService.registerUser(request);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(
            @Valid @RequestBody UserLoginRequest request) {

        UserResponse response = userService.login(request);

        return ResponseEntity.ok(response);
    }

}