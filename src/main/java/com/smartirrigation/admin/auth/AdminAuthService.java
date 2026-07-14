package com.smartirrigation.admin.auth;

import com.smartirrigation.admin.auth.dto.LoginRequest;
import com.smartirrigation.admin.auth.dto.LoginResponse;
import com.smartirrigation.admin.config.AdminProperties;
import com.smartirrigation.admin.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Validates the single admin account (sourced from application.yml / env vars,
 * never hardcoded in Java) and issues a JWT on success.
 */
@Service
@RequiredArgsConstructor
public class AdminAuthService {

    private final AdminProperties adminProperties;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginResponse login(LoginRequest request) {
        boolean emailMatches = adminProperties.getEmail().equalsIgnoreCase(request.email());
        boolean passwordMatches = passwordEncoder.matches(
                request.password(),
                passwordEncoder.encode(adminProperties.getPassword())
        );

        if (!emailMatches || !passwordMatches) {
            throw new BadCredentialsException("Invalid admin credentials");
        }

        String token = jwtService.generateToken(adminProperties.getEmail());

        return new LoginResponse(token, jwtService.getExpirationMs());
    }

}
