package com.lovable.lovable.controller;

import com.lovable.lovable.dto.Auth.LoginRequest;
import com.lovable.lovable.dto.Auth.SignUpRequest;
import com.lovable.lovable.dto.Auth.SignUpResponse;
import com.lovable.lovable.dto.Auth.UserProfile;
import com.lovable.lovable.service.AuthService;
import com.lovable.lovable.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/signup")
    private ResponseEntity<SignUpResponse> signUp(@RequestBody SignUpRequest signUpRequest){
        return new ResponseEntity<SignUpResponse>(authService.signup(signUpRequest), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    private ResponseEntity<SignUpResponse> login (@RequestBody LoginRequest loginRequest){
            return ResponseEntity.ok(authService.login(loginRequest));
    }
    @GetMapping("/me")
    private ResponseEntity<UserProfile> getProfile(){
        return ResponseEntity.ok(userService.getProfile(1L));
    }
}
