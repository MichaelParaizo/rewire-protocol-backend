package com.rewire.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SosPromptDto {

    private Long id;
    private int promptNumber;
    private String title;
    private String content;
}
