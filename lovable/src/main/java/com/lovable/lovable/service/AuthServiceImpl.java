package com.lovable.lovable.service;

import com.lovable.lovable.AuthUtils;
import com.lovable.lovable.Repository.UserRepo;
import com.lovable.lovable.dto.Auth.JwtInfo;
import com.lovable.lovable.dto.Auth.LoginRequest;
import com.lovable.lovable.dto.Auth.SignUpRequest;
import com.lovable.lovable.dto.Auth.SignUpResponse;
import com.lovable.lovable.entity.User;
import com.lovable.lovable.exceptionHandler.AuthException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{
    UserRepo userRepo;
    PasswordEncoder passwordEncoder;
    AuthUtils authUtils;
    AuthenticationManager authenticationManager;

    @Override
    public SignUpResponse signup(SignUpRequest signUpRequest) {

        UserDetails userDetails =userRepo.findByEmail(signUpRequest.email());
        if(userDetails!=null){
            throw new AuthException("User already exists. Try to login");
        }
        User user =User.builder()
                .name(signUpRequest.name())
                .createdAt(Instant.now())
                .passwordHash(passwordEncoder.encode(signUpRequest.password()))
                .email(signUpRequest.email())
                .build();

        userRepo.save(user);

        String token = authUtils.generateJwtToken(new JwtInfo(user.getEmail(), user.getId()));

        return new SignUpResponse(user.getName(),user.getEmail(),token);
    }

    @Override
    public SignUpResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.email(),loginRequest.password()));

        if(!authentication.isAuthenticated()) throw new AuthException("Invalid username or password");

        User user= (User) authentication.getPrincipal();

        String token = authUtils.generateJwtToken(new JwtInfo(user.getEmail(), user.getId()));

        return new SignUpResponse(user.getName(),user.getEmail(),token);
    }
}
