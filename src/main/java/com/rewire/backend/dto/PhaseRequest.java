package com.rewire.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PhaseRequest {

    @NotNull(message = "phaseNumber is required")
    private Integer phaseNumber;

    @NotBlank(message = "title is required")
    private String title;

    private String subtitle;

    @NotBlank(message = "content is required")
    private String content;

    @NotNull(message = "orderIndex is required")
    private Integer orderIndex;
}
