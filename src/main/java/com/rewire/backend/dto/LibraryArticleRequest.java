package com.rewire.backend.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LibraryArticleRequest {

    @NotBlank(message = "title is required")
    private String title;

    private String subtitle;

    @NotBlank(message = "content is required")
    private String content;

    private String imageUrl;

    private LocalDateTime publishedAt;

    private boolean premium;
}
