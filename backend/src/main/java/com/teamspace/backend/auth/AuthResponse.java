package com.teamspace.backend.auth;

import com.teamspace.backend.user.Role;

public record AuthResponse(String token, String name, String email, Role role) {
}
