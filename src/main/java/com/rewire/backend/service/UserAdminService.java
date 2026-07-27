package com.rewire.backend.service;

import com.rewire.backend.dto.AdminUserDto;
import com.rewire.backend.model.User;
import com.rewire.backend.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserAdminService {

    private final UserRepository userRepository;

    public List<AdminUserDto> listAll() {
        return userRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::toDto)
                .toList();
    }

    private AdminUserDto toDto(User user) {
        return new AdminUserDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getWhatsapp(),
                user.isHasLifetimeAccess(),
                user.isSubscriber(),
                user.getSubscriptionExpiresAt(),
                user.getCreatedAt(),
                user.getRole().name());
    }
}
