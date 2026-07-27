package com.rewire.backend.controller;

import com.rewire.backend.dto.SosAudioDto;
import com.rewire.backend.dto.SosPromptDto;
import com.rewire.backend.service.SosService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sos")
@RequiredArgsConstructor
public class SosController {

    private final SosService sosService;

    @GetMapping("/prompts")
    public List<SosPromptDto> listPrompts(Authentication authentication) {
        return sosService.listPrompts(authentication.getName());
    }

    @GetMapping("/audios")
    public List<SosAudioDto> listAudios(Authentication authentication) {
        return sosService.listAudios(authentication.getName());
    }
}
