package com.smartirrigation.admin.auth.dto;

public record LoginResponse(String token, long expiresInMs) {
}
