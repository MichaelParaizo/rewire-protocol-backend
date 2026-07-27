package com.rewire.backend.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Diferente do LibraryArticleDto publico: aqui nao existe "locked" - o
 * admin sempre ve o artigo completo, premium ou nao.
 */
@Getter
@AllArgsConstructor
public class AdminLibraryArticleDto {

    private Long id;
    private String title;
    private String subtitle;
    private String content;
    private String imageUrl;
    private LocalDateTime publishedAt;
    private boolean premium;
}
