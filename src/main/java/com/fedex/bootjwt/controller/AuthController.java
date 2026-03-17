package com.fedex.bootjwt.controller;

import com.fedex.bootjwt.dto.LoginRequest;
import com.fedex.bootjwt.dto.LoginResponse;
import com.fedex.bootjwt.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Base64;

/**
 * Handles REST-based authentication. Returns a JWT on successful login.
 * <p>
 * POST /api/auth/login
 * Body: { "username": "admin", "password": "YWRtaW4xMjM=" }
 * (password must be Base64-encoded — YWRtaW4xMjM= = admin123)
 * Response: { "token": "...", "username": "admin", "role": "ROLE_ADMIN" }
 * <p>
 * For form-based login see POST /login (application/x-www-form-urlencoded,
 * plain-text password).
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        // The REST client sends a Base64-encoded password; decode it first so
        // BCrypt can compare against the stored hash of the plain-text password.
        String plainPassword = decodeBase64(request.getPassword());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), plainPassword)
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtUtil.generateToken(userDetails);
        String role = userDetails.getAuthorities().stream()
                .findFirst()
                .map(a -> a.getAuthority())
                .orElse("");

        return ResponseEntity.ok(new LoginResponse(token, userDetails.getUsername(), role));
    }

    /**
     * Decodes a Base64-encoded string.  If the input is not valid Base64 it is
     * returned unchanged, so plain-text passwords still work as a fallback.
     */
    private String decodeBase64(String value) {
        try {
            return new String(Base64.getDecoder().decode(value));
        } catch (IllegalArgumentException ex) {
            return value; // not Base64 — use as-is
        }
    }
}
