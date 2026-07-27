package com.rewire.backend.config;

import com.rewire.backend.model.Role;
import com.rewire.backend.model.User;
import com.rewire.backend.repository.UserRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * ============================================================================
 * TEMPORARIO - REMOVER DEPOIS.
 *
 * So existe para criar usuarios de teste e permitir validar login e as
 * regras de acesso manualmente, enquanto nao existe o fluxo real de criacao
 * de usuario (que vai acontecer via pagamento, mais pra frente). Roda uma
 * vez a cada start da aplicacao, e nao faz nada se o usuario ja existir.
 * ============================================================================
 */
@Slf4j
@Component
@Order(1) // roda antes do DevContentSeeder
@RequiredArgsConstructor
public class DevUserSeeder implements CommandLineRunner {

    private static final String TEST_EMAIL = "teste@rewire.app";
    private static final String TEST_PASSWORD = "Teste@123";

    private static final String SUBSCRIBER_EMAIL = "assinante@rewire.app";
    private static final String SUBSCRIBER_PASSWORD = "Assinante@123";

    private static final String ADMIN_EMAIL = "admin@rewire.app";
    private static final String ADMIN_PASSWORD = "Admin@123";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Usuario com acesso vitalicio, mas SEM assinatura ativa.
        seedUser(TEST_EMAIL, TEST_PASSWORD, "Usuario de Teste", true, false, null, Role.USER);

        // Usuario com acesso vitalicio E assinatura ativa (premium liberado).
        seedUser(SUBSCRIBER_EMAIL, SUBSCRIBER_PASSWORD, "Usuario Assinante", true, true,
                LocalDateTime.now().plusMonths(1), Role.USER);

        // Administrador - usado para testar os endpoints /api/admin/**.
        seedUser(ADMIN_EMAIL, ADMIN_PASSWORD, "Administrador", true, false, null, Role.ADMIN);
    }

    private void seedUser(String email, String password, String name, boolean hasLifetimeAccess,
            boolean isSubscriber, LocalDateTime subscriptionExpiresAt, Role role) {
        if (userRepository.existsByEmail(email)) {
            return;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setHasLifetimeAccess(hasLifetimeAccess);
        user.setSubscriber(isSubscriber);
        user.setSubscriptionExpiresAt(subscriptionExpiresAt);
        user.setRole(role);

        userRepository.save(user);

        log.warn("[DEV-SEED] Usuario criado -> email: {} | senha: {} | role: {} | lifetime: {} | assinante: {}",
                email, password, role, hasLifetimeAccess, isSubscriber);
    }
}
