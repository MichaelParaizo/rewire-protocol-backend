package com.rewire.backend.controller.admin;

import com.rewire.backend.dto.AdminSosAudioDto;
import com.rewire.backend.dto.SosAudioRequest;
import com.rewire.backend.dto.SosPromptDto;
import com.rewire.backend.dto.SosPromptRequest;
import com.rewire.backend.service.SosAdminService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/sos")
@RequiredArgsConstructor
public class SosAdminController {

    private final SosAdminService sosAdminService;

    // ---- Prompts ----

    @GetMapping("/prompts")
    public List<SosPromptDto> listPrompts() {
        return sosAdminService.listPrompts();
    }

    @PostMapping("/prompts")
    @ResponseStatus(HttpStatus.CREATED)
    public SosPromptDto createPrompt(@Valid @RequestBody SosPromptRequest request) {
        return sosAdminService.createPrompt(request);
    }

    @PutMapping("/prompts/{id}")
    public SosPromptDto updatePrompt(@PathVariable Long id, @Valid @RequestBody SosPromptRequest request) {
        return sosAdminService.updatePrompt(id, request);
    }

    @DeleteMapping("/prompts/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePrompt(@PathVariable Long id) {
        sosAdminService.deletePrompt(id);
    }

    // ---- Audios ----

    @GetMapping("/audios")
    public List<AdminSosAudioDto> listAudios() {
        return sosAdminService.listAudios();
    }

    @PostMapping("/audios")
    @ResponseStatus(HttpStatus.CREATED)
    public AdminSosAudioDto createAudio(@Valid @RequestBody SosAudioRequest request) {
        return sosAdminService.createAudio(request);
    }

    @PutMapping("/audios/{id}")
    public AdminSosAudioDto updateAudio(@PathVariable Long id, @Valid @RequestBody SosAudioRequest request) {
        return sosAdminService.updateAudio(id, request);
    }

    @DeleteMapping("/audios/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAudio(@PathVariable Long id) {
        sosAdminService.deleteAudio(id);
    }
}
