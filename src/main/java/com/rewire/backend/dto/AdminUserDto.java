package com.rewire.backend.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Nunca inclui passwordHash - so os dados que o admin precisa pra saber
 * quem comprou e qual o nivel de acesso de cada um.
 */
@Getter
@AllArgsConstructor
public class AdminUserDto {

    private Long id;
    private String name;
    private String email;
    private String whatsapp;
    private boolean hasLifetimeAccess;
    private boolean subscriber;
    private LocalDateTime subscriptionExpiresAt;
    private LocalDateTime createdAt;
    private String role;
}
