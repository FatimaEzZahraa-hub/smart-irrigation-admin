package com.smartirrigation.admin.user;

import com.smartirrigation.admin.entity.User;
import com.smartirrigation.admin.repository.UserRepository;
import com.smartirrigation.admin.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

/**
 * Admin-facing user operations: list, view, enable, disable. The only field
 * this service ever writes is "active" — email, username, and password_hash
 * are read but never set, and there is no delete/create path at all (none
 * exists in UserRepository either).
 */
@Service
@RequiredArgsConstructor
public class UserAdminService {

    private final UserRepository userRepository;

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public UserResponse getUserById(UUID id) {
        return toResponse(findUserOrThrow(id));
    }

    public UserResponse enableUser(UUID id) {
        User user = findUserOrThrow(id);
        user.setActive(true);
        return toResponse(userRepository.save(user));
    }

    public UserResponse disableUser(UUID id) {
        User user = findUserOrThrow(id);
        user.setActive(false);
        return toResponse(userRepository.save(user));
    }

    private User findUserOrThrow(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getUsername(),
                user.isActive(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

}
