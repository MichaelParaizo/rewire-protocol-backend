package com.rewire.backend.service;

import com.rewire.backend.dto.PhaseDto;
import com.rewire.backend.dto.PhaseRequest;
import com.rewire.backend.exception.ResourceNotFoundException;
import com.rewire.backend.model.Phase;
import com.rewire.backend.repository.PhaseRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * CRUD de fases para a area de admin. Separado do PhaseService (que e o
 * usado pelo app do usuario final) porque aqui nao ha nenhuma checagem de
 * acesso vitalicio/assinatura - quem chega ate aqui ja passou pelo filtro
 * de ROLE_ADMIN no SecurityConfig.
 */
@Service
@RequiredArgsConstructor
public class PhaseAdminService {

    private final PhaseRepository phaseRepository;

    public List<PhaseDto> listAll() {
        return phaseRepository.findAllByOrderByOrderIndexAsc().stream()
                .map(this::toDto)
                .toList();
    }

    public PhaseDto create(PhaseRequest request) {
        Phase phase = new Phase();
        applyRequest(phase, request);
        return toDto(phaseRepository.save(phase));
    }

    public PhaseDto update(Long id, PhaseRequest request) {
        Phase phase = phaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Phase not found"));
        applyRequest(phase, request);
        return toDto(phaseRepository.save(phase));
    }

    public void delete(Long id) {
        if (!phaseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Phase not found");
        }
        phaseRepository.deleteById(id);
    }

    private void applyRequest(Phase phase, PhaseRequest request) {
        phase.setPhaseNumber(request.getPhaseNumber());
        phase.setTitle(request.getTitle());
        phase.setSubtitle(request.getSubtitle());
        phase.setContent(request.getContent());
        phase.setOrderIndex(request.getOrderIndex());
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
