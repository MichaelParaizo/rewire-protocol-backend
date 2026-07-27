package com.rewire.backend.controller;

import com.rewire.backend.dto.ProgressResponse;
import com.rewire.backend.service.UserProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/progress")
@RequiredArgsConstructor
public class UserProgressController {

    private final UserProgressService userProgressService;

    @GetMapping
    public ProgressResponse getProgress(Authentication authentication) {
        return userProgressService.getProgress(authentication.getName());
    }

    @PostMapping("/protocol/start")
    public ProgressResponse startProtocol(Authentication authentication) {
        return userProgressService.startProtocol(authentication.getName());
    }

    @PostMapping("/protocol/restart")
    public ProgressResponse restartProtocol(Authentication authentication) {
        return userProgressService.restartProtocol(authentication.getName());
    }

    @PostMapping("/phase/{phaseId}/complete")
    public ProgressResponse completePhase(Authentication authentication, @PathVariable Long phaseId) {
        return userProgressService.completePhase(authentication.getName(), phaseId);
    }

    @PostMapping("/sos/used")
    public ProgressResponse incrementSosUsed(Authentication authentication) {
        return userProgressService.incrementSosUsed(authentication.getName());
    }

    @PostMapping("/heartbeat")
    public ProgressResponse heartbeat(Authentication authentication) {
        return userProgressService.heartbeat(authentication.getName());
    }
}
