package com.rewire.backend.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Usado tanto na lista quanto no detalhe. Quando "locked" for true, o
 * campo "content" vem nulo - o front usa isso pra mostrar o cadeado.
 */
@Getter
@AllArgsConstructor
public class LibraryArticleDto {

    private Long id;
    private String title;
    private String subtitle;
    private String imageUrl;
    private LocalDateTime publishedAt;
    private boolean premium;
    private boolean locked;
    private String content;
}
