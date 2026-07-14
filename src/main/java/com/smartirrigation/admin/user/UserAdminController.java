package com.smartirrigation.admin.user;

import com.smartirrigation.admin.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

/**
 * User management for admins: list, view, enable, disable only. Protected by
 * the existing JWT filter chain (SecurityConfig requires authentication for
 * all /api/admin/** paths except /api/admin/auth/login) — no security change
 * was needed for this controller.
 */
@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class UserAdminController {

    private final UserAdminService userAdminService;

    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userAdminService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable UUID id) {
        return userAdminService.getUserById(id);
    }

    @PatchMapping("/{id}/enable")
    public UserResponse enableUser(@PathVariable UUID id) {
        return userAdminService.enableUser(id);
    }

    @PatchMapping("/{id}/disable")
    public UserResponse disableUser(@PathVariable UUID id) {
        return userAdminService.disableUser(id);
    }

}
