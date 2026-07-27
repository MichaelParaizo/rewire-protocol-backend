package com.rewire.backend.service;

import com.rewire.backend.exception.ForbiddenContentException;
import com.rewire.backend.model.User;
import com.rewire.backend.repository.UserRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Reune toda a logica de "o que este usuario pode ver": tem acesso vitalicio
 * ao nucleo? e assinante ativo (para conteudo premium)? Centralizado aqui
 * para os services de conteudo (fases, biblioteca, sos) nao repetirem essa
 * checagem cada um com sua propria copia.
 */
@Service
@RequiredArgsConstructor
public class AccessService {

    private final UserRepository userRepository;

    public User getCurrentUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("Authenticated user not found: " + email));
    }

    public boolean hasLifetimeAccess(User user) {
        return user.isHasLifetimeAccess();
    }

    /**
     * Assinante ativo = marcado como assinante E a assinatura ainda nao venceu.
     */
    public boolean isActiveSubscriber(User user) {
        return user.isSubscriber()
                && user.getSubscriptionExpiresAt() != null
                && user.getSubscriptionExpiresAt().isAfter(LocalDateTime.now());
    }

    /**
     * Usado pelo conteudo "nucleo" (fases, sos): ou o usuario comprou o
     * acesso vitalicio, ou nem entra - sem versao "bloqueada" parcial aqui.
     */
    public void requireLifetimeAccess(User user) {
        if (!hasLifetimeAccess(user)) {
            throw new ForbiddenContentException("This content requires lifetime access.");
        }
    }
}
