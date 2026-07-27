package com.rewire.backend.controller;

import com.rewire.backend.dto.LibraryArticleDto;
import com.rewire.backend.service.LibraryArticleService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/library")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryArticleService libraryArticleService;

    @GetMapping
    public List<LibraryArticleDto> listArticles(Authentication authentication) {
        return libraryArticleService.listArticles(authentication.getName());
    }

    @GetMapping("/{id}")
    public LibraryArticleDto getArticle(Authentication authentication, @PathVariable Long id) {
        return libraryArticleService.getArticle(authentication.getName(), id);
    }
}
