package com.rewire.backend.controller;

import com.rewire.backend.dto.PhaseDto;
import com.rewire.backend.service.PhaseService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/phases")
@RequiredArgsConstructor
public class PhaseController {

    private final PhaseService phaseService;

    @GetMapping
    public List<PhaseDto> listPhases(Authentication authentication) {
        return phaseService.listPhases(authentication.getName());
    }

    @GetMapping("/{id}")
    public PhaseDto getPhase(Authentication authentication, @PathVariable Long id) {
        return phaseService.getPhase(authentication.getName(), id);
    }
}
