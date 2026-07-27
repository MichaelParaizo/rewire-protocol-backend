package com.rewire.backend.service;

import com.rewire.backend.dto.LibraryArticleDto;
import com.rewire.backend.exception.ResourceNotFoundException;
import com.rewire.backend.model.LibraryArticle;
import com.rewire.backend.model.User;
import com.rewire.backend.repository.LibraryArticleRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LibraryArticleService {

    private final LibraryArticleRepository libraryArticleRepository;
    private final AccessService accessService;

    // Biblioteca nao exige acesso vitalicio - qualquer usuario autenticado
    // pode ver a lista. A unica trava e por artigo (premium + assinatura).
    public List<LibraryArticleDto> listArticles(String email) {
        User user = accessService.getCurrentUser(email);

        return libraryArticleRepository.findAllByOrderByPublishedAtDesc().stream()
                .map(article -> toDto(article, user))
                .toList();
    }

    public LibraryArticleDto getArticle(String email, Long id) {
        User user = accessService.getCurrentUser(email);

        LibraryArticle article = libraryArticleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article not found"));

        return toDto(article, user);
    }

    private LibraryArticleDto toDto(LibraryArticle article, User user) {
        boolean locked = article.isPremium() && !accessService.isActiveSubscriber(user);

        return new LibraryArticleDto(
                article.getId(),
                article.getTitle(),
                article.getSubtitle(),
                article.getImageUrl(),
                article.getPublishedAt(),
                article.isPremium(),
                locked,
                locked ? null : article.getContent());
    }
}
