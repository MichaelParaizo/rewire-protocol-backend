package com.rewire.backend.service;

import com.rewire.backend.dto.SosAudioDto;
import com.rewire.backend.dto.SosPromptDto;
import com.rewire.backend.model.SosAudio;
import com.rewire.backend.model.User;
import com.rewire.backend.repository.SosAudioRepository;
import com.rewire.backend.repository.SosPromptRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SosService {

    private final SosPromptRepository sosPromptRepository;
    private final SosAudioRepository sosAudioRepository;
    private final AccessService accessService;

    // Prompts nao tem conceito de premium: e tudo-ou-nada, igual as fases.
    public List<SosPromptDto> listPrompts(String email) {
        User user = accessService.getCurrentUser(email);
        accessService.requireLifetimeAccess(user);

        return sosPromptRepository.findAllByOrderByPromptNumberAsc().stream()
                .map(prompt -> new SosPromptDto(prompt.getId(), prompt.getPromptNumber(), prompt.getTitle(),
                        prompt.getContent()))
                .toList();
    }

    // Acesso ao SOS como um todo exige acesso vitalicio; dentro da lista,
    // os audios premium aparecem bloqueados pra quem nao e assinante ativo
    // (mesma regra da Biblioteca).
    public List<SosAudioDto> listAudios(String email) {
        User user = accessService.getCurrentUser(email);
        accessService.requireLifetimeAccess(user);

        return sosAudioRepository.findAllByOrderByIdAsc().stream()
                .map(audio -> toDto(audio, user))
                .toList();
    }

    private SosAudioDto toDto(SosAudio audio, User user) {
        boolean locked = audio.isPremium() && !accessService.isActiveSubscriber(user);

        return new SosAudioDto(
                audio.getId(),
                audio.getTitle(),
                audio.getDescription(),
                locked ? null : audio.getAudioUrl(),
                audio.isPremium(),
                locked);
    }
}
