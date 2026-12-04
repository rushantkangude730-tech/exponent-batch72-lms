package com.exponent.auth.service;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.exponent.auth.client.UserClient;
import com.exponent.auth.dto.LoginRequest;
import com.exponent.auth.dto.LoginResponse;
import com.exponent.auth.dto.UserAuthResponse;
import com.exponent.auth.service.AuthService;
import com.exponent.auth.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserClient userClient;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public LoginResponse login(LoginRequest request) {

        UserAuthResponse user =
                userClient.getUserByEmail(request.getEmail());

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new DisabledException("User account is inactive.");
        }

        if (Boolean.TRUE.equals(user.getAccountLocked())) {
            throw new LockedException("User account is locked.");
        }

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new BadCredentialsException("Invalid email or password.");
        }
        
        String token = jwtUtil.generateToken(
                user.getId(),
                user.getEmail(),
                user.getRoles()
        );
        

        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .userId(user.getId())
                .email(user.getEmail())
                .roles(user.getRoles())
                .build();
    }
}
