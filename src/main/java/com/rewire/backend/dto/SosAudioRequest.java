package com.rewire.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SosAudioRequest {

    @NotBlank(message = "title is required")
    private String title;

    private String description;

    @NotBlank(message = "audioUrl is required")
    private String audioUrl;

    private boolean premium;
}
