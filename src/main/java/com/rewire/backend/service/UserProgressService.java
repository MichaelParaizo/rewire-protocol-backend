package com.rewire.backend.service;

import com.rewire.backend.dto.ProgressResponse;
import com.rewire.backend.exception.ResourceNotFoundException;
import com.rewire.backend.model.Phase;
import com.rewire.backend.model.User;
import com.rewire.backend.model.UserPhaseCompletion;
import com.rewire.backend.model.UserProgress;
import com.rewire.backend.repository.PhaseRepository;
import com.rewire.backend.repository.UserPhaseCompletionRepository;
import com.rewire.backend.repository.UserProgressRepository;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserProgressService {

    private static final int PROTOCOL_TOTAL_HOURS = 72;

    private final UserProgressRepository userProgressRepository;
    private final UserPhaseCompletionRepository userPhaseCompletionRepository;
    private final PhaseRepository phaseRepository;
    private final AccessService accessService;

    public ProgressResponse getProgress(String email) {
        User user = accessService.getCurrentUser(email);
        UserProgress progress = getOrCreateProgress(user);
        return toResponse(progress);
    }

    @Transactional
    public ProgressResponse startProtocol(String email) {
        User user = accessService.getCurrentUser(email);
        UserProgress progress = getOrCreateProgress(user);

        if (progress.getProtocolStartedAt() == null) {
            progress.setProtocolStartedAt(nowUtc());
            userProgressRepository.save(progress);
        }

        return toResponse(progress);
    }

    /**
     * Reinicia o cronometro do protocolo (recaida): sempre redefine
     * protocolStartedAt para agora, mesmo se ja estava rodando. Nao mexe em
     * streak/longestStreak/chaptersRead/sosUsedCount - isso sao conquistas
     * do usuario, nao fazem parte do cronometro.
     */
    @Transactional
    public ProgressResponse restartProtocol(String email) {
        User user = accessService.getCurrentUser(email);
        UserProgress progress = getOrCreateProgress(user);

        progress.setProtocolStartedAt(nowUtc());
        userProgressRepository.save(progress);

        return toResponse(progress);
    }

    @Transactional
    public ProgressResponse completePhase(String email, Long phaseId) {
        User user = accessService.getCurrentUser(email);
        UserProgress progress = getOrCreateProgress(user);

        Phase phase = phaseRepository.findById(phaseId)
                .orElseThrow(() -> new ResourceNotFoundException("Phase not found"));

        boolean alreadyCompleted = userPhaseCompletionRepository.existsByUserAndPhase(user, phase);
        if (!alreadyCompleted) {
            UserPhaseCompletion completion = new UserPhaseCompletion();
            completion.setUser(user);
            completion.setPhase(phase);
            completion.setCompletedAt(nowUtc());
            userPhaseCompletionRepository.save(completion);

            progress.setChaptersRead(progress.getChaptersRead() + 1);
            userProgressRepository.save(progress);
        }

        return toResponse(progress);
    }

    @Transactional
    public ProgressResponse incrementSosUsed(String email) {
        User user = accessService.getCurrentUser(email);
        UserProgress progress = getOrCreateProgress(user);

        progress.setSosUsedCount(progress.getSosUsedCount() + 1);
        userProgressRepository.save(progress);

        return toResponse(progress);
    }

    @Transactional
    public ProgressResponse heartbeat(String email) {
        User user = accessService.getCurrentUser(email);
        UserProgress progress = getOrCreateProgress(user);

        applyStreak(progress, nowUtc());
        userProgressRepository.save(progress);

        return toResponse(progress);
    }

    /**
     * Regra do streak: mesmo dia calendario (UTC) nao muda nada; dia
     * seguinte incrementa; qualquer lacuna maior reseta para 1.
     */
    private void applyStreak(UserProgress progress, LocalDateTime now) {
        LocalDate today = now.toLocalDate();
        LocalDateTime last = progress.getLastActivityAt();

        if (last == null) {
            progress.setCurrentStreak(1);
        } else {
            LocalDate lastDate = last.toLocalDate();
            if (lastDate.equals(today)) {
                // mesmo dia calendario: streak nao muda
            } else if (lastDate.equals(today.minusDays(1))) {
                progress.setCurrentStreak(progress.getCurrentStreak() + 1);
            } else {
                progress.setCurrentStreak(1);
            }
        }

        if (progress.getCurrentStreak() > progress.getLongestStreak()) {
            progress.setLongestStreak(progress.getCurrentStreak());
        }

        progress.setLastActivityAt(now);
    }

    private UserProgress getOrCreateProgress(User user) {
        return userProgressRepository.findByUser(user)
                .orElseGet(() -> {
                    UserProgress progress = new UserProgress();
                    progress.setUser(user);
                    return userProgressRepository.save(progress);
                });
    }

    private ProgressResponse toResponse(UserProgress progress) {
        int hour = computeProtocolHour(progress);
        boolean completed = hour >= PROTOCOL_TOTAL_HOURS;

        return new ProgressResponse(
                hour,
                PROTOCOL_TOTAL_HOURS,
                completed,
                progress.getCurrentStreak(),
                progress.getLongestStreak(),
                progress.getChaptersRead(),
                progress.getSosUsedCount());
    }

    private int computeProtocolHour(UserProgress progress) {
        if (progress.getProtocolStartedAt() == null) {
            return 0;
        }

        long hoursElapsed = Duration.between(progress.getProtocolStartedAt(), nowUtc()).toHours();
        return (int) Math.min(Math.max(hoursElapsed, 0), PROTOCOL_TOTAL_HOURS);
    }

    private LocalDateTime nowUtc() {
        return LocalDateTime.now(ZoneOffset.UTC);
    }
}
