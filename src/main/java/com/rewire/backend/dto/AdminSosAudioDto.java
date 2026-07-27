package com.rewire.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Diferente do SosAudioDto publico: aqui nao existe "locked" - o admin
 * sempre ve o audioUrl completo, premium ou nao.
 */
@Getter
@AllArgsConstructor
public class AdminSosAudioDto {

    private Long id;
    private String title;
    private String description;
    private String audioUrl;
    private boolean premium;
}
