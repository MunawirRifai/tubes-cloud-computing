package com.booking.app.controller;

import com.booking.app.dto.request.LoginRequest;
import com.booking.app.dto.request.RegisterRequest;
import com.booking.app.dto.response.ApiResponse;
import com.booking.app.service.AuthService;

import jakarta.validation.Valid;
import java.util.Map;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegisterRequest r
    ) {
        authService.register(r);
        return ResponseEntity.status(201)
                .body(Map.of(
                        "status", "success",
                        "message", "Registration successful, please login"
                ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginRequest r
    ) {
        return ResponseEntity.ok(authService.login(r));
    }

    @PostMapping("/logout")
        public ResponseEntity<?> logout() {
    return ResponseEntity.ok(
        new ApiResponse("success", "Logout successful")
    );
}

}
