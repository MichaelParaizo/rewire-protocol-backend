package com.rewire.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PhaseDto {

    private Long id;
    private int phaseNumber;
    private String title;
    private String subtitle;
    private String content;
    private int orderIndex;
}
