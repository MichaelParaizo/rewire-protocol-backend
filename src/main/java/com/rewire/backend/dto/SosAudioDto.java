package com.rewire.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Quando "locked" for true, "audioUrl" vem nulo - front nao ganha acesso
 * ao arquivo de audio de verdade, so ve titulo/descricao com cadeado.
 */
@Getter
@AllArgsConstructor
public class SosAudioDto {

    private Long id;
    private String title;
    private String description;
    private String audioUrl;
    private boolean premium;
    private boolean locked;
}
