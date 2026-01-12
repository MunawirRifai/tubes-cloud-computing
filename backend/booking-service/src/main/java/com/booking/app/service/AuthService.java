package com.booking.app.service;

import com.booking.app.dto.request.LoginRequest;
import com.booking.app.dto.request.RegisterRequest;
import com.booking.app.dto.response.LoginResponse;
import com.booking.app.entity.User;
import com.booking.app.repository.UserRepository;
import com.booking.app.security.JwtUtil;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public void register(RegisterRequest r) {

        if (!r.getPassword().equals(r.getConfirmPassword())) {
            throw new RuntimeException("Password mismatch");
        }

        if (userRepository.findByUsername(r.getUsername()).isPresent()) {
            throw new RuntimeException("Username exists");
        }

        User user = new User();
        user.setFullname(r.getFullname());
        user.setUsername(r.getUsername());
        user.setPhone(r.getPhone());
        user.setEmail(r.getEmail());
        user.setPassword(r.getPassword());   // ❗ JANGAN encode
        user.setRole("USER");

        userRepository.save(user);
    }

    public LoginResponse login(LoginRequest r) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        r.getUsername(),
                        r.getPassword()
                )
        );

        User user = userRepository.findByUsername(r.getUsername()).orElseThrow();

        String token = jwtUtil.generateToken(user.getUsername());

        return new LoginResponse(
                "success",
                "Login successful",
                Map.of(
                        "token", token,
                        "role", user.getRole()
                )
        );
    }
}
