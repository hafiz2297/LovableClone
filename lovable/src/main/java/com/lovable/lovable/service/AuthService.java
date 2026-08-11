package com.lovable.lovable.service;

import com.lovable.lovable.dto.Auth.LoginRequest;
import com.lovable.lovable.dto.Auth.SignUpRequest;
import com.lovable.lovable.dto.Auth.SignUpResponse;
import org.springframework.http.HttpStatusCode;

public interface AuthService {
    SignUpResponse signup(SignUpRequest signUpRequest);

    SignUpResponse login(LoginRequest loginRequest);
}
