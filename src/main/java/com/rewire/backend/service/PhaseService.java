package com.rewire.backend.service;

import com.rewire.backend.dto.PhaseDto;
import com.rewire.backend.exception.ResourceNotFoundException;
import com.rewire.backend.model.Phase;
import com.rewire.backend.model.User;
import com.rewire.backend.repository.PhaseRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PhaseService {

    private final PhaseRepository phaseRepository;
    private final AccessService accessService;

    public List<PhaseDto> listPhases(String email) {
        User user = accessService.getCurrentUser(email);
        accessService.requireLifetimeAccess(user);

        return phaseRepository.findAllByOrderByOrderIndexAsc().stream()
                .map(this::toDto)
                .toList();
    }

    public PhaseDto getPhase(String email, Long id) {
        User user = accessService.getCurrentUser(email);
        accessService.requireLifetimeAccess(user);

        Phase phase = phaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Phase not found"));

        return toDto(phase);
    }

    private PhaseDto toDto(Phase phase) {
        return new PhaseDto(
                phase.getId(),
                phase.getPhaseNumber(),
                phase.getTitle(),
                phase.getSubtitle(),
                phase.getContent(),
                phase.getOrderIndex());
    }
}
