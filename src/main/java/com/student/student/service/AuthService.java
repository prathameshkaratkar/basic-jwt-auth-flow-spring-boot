package com.student.student.service;

import com.student.student.DTO.AuthResponse;
import com.student.student.DTO.LoginRequest;
import com.student.student.DTO.RegisterRequest;
import com.student.student.entity.User;
import com.student.student.repository.UserRepository;
import com.student.student.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtUtils jwtUtils;

    public String register(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));

        repository.save(user);

        return "User Registered";
    }

    public AuthResponse login(LoginRequest request) {
        User user = repository.findByEmail(request.getEmail()).orElseThrow(()->new RuntimeException("Invalid Email"));

        if(!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Credentials");
        }

        String token = jwtUtils.generateToken(user.getEmail());

        return new AuthResponse(token);
    }


}
