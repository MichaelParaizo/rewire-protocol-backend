package com.rewire.backend.service;

import com.rewire.backend.dto.AdminSosAudioDto;
import com.rewire.backend.dto.SosAudioRequest;
import com.rewire.backend.dto.SosPromptDto;
import com.rewire.backend.dto.SosPromptRequest;
import com.rewire.backend.exception.ResourceNotFoundException;
import com.rewire.backend.model.SosAudio;
import com.rewire.backend.model.SosPrompt;
import com.rewire.backend.repository.SosAudioRepository;
import com.rewire.backend.repository.SosPromptRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SosAdminService {

    private final SosPromptRepository sosPromptRepository;
    private final SosAudioRepository sosAudioRepository;

    // ---- Prompts ----

    public List<SosPromptDto> listPrompts() {
        return sosPromptRepository.findAllByOrderByPromptNumberAsc().stream()
                .map(this::toDto)
                .toList();
    }

    public SosPromptDto createPrompt(SosPromptRequest request) {
        SosPrompt prompt = new SosPrompt();
        applyRequest(prompt, request);
        return toDto(sosPromptRepository.save(prompt));
    }

    public SosPromptDto updatePrompt(Long id, SosPromptRequest request) {
        SosPrompt prompt = sosPromptRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prompt not found"));
        applyRequest(prompt, request);
        return toDto(sosPromptRepository.save(prompt));
    }

    public void deletePrompt(Long id) {
        if (!sosPromptRepository.existsById(id)) {
            throw new ResourceNotFoundException("Prompt not found");
        }
        sosPromptRepository.deleteById(id);
    }

    // ---- Audios ----

    public List<AdminSosAudioDto> listAudios() {
        return sosAudioRepository.findAllByOrderByIdAsc().stream()
                .map(this::toDto)
                .toList();
    }

    public AdminSosAudioDto createAudio(SosAudioRequest request) {
        SosAudio audio = new SosAudio();
        applyRequest(audio, request);
        return toDto(sosAudioRepository.save(audio));
    }

    public AdminSosAudioDto updateAudio(Long id, SosAudioRequest request) {
        SosAudio audio = sosAudioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Audio not found"));
        applyRequest(audio, request);
        return toDto(sosAudioRepository.save(audio));
    }

    public void deleteAudio(Long id) {
        if (!sosAudioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Audio not found");
        }
        sosAudioRepository.deleteById(id);
    }

    // ---- mapeamento ----

    private void applyRequest(SosPrompt prompt, SosPromptRequest request) {
        prompt.setPromptNumber(request.getPromptNumber());
        prompt.setTitle(request.getTitle());
        prompt.setContent(request.getContent());
    }

    private void applyRequest(SosAudio audio, SosAudioRequest request) {
        audio.setTitle(request.getTitle());
        audio.setDescription(request.getDescription());
        audio.setAudioUrl(request.getAudioUrl());
        audio.setPremium(request.isPremium());
    }

    private SosPromptDto toDto(SosPrompt prompt) {
        return new SosPromptDto(prompt.getId(), prompt.getPromptNumber(), prompt.getTitle(), prompt.getContent());
    }

    private AdminSosAudioDto toDto(SosAudio audio) {
        return new AdminSosAudioDto(
                audio.getId(), audio.getTitle(), audio.getDescription(), audio.getAudioUrl(), audio.isPremium());
    }
}
