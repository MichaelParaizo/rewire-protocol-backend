package com.rewire.backend.service;

import com.rewire.backend.dto.AdminLibraryArticleDto;
import com.rewire.backend.dto.LibraryArticleRequest;
import com.rewire.backend.exception.ResourceNotFoundException;
import com.rewire.backend.model.LibraryArticle;
import com.rewire.backend.repository.LibraryArticleRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LibraryArticleAdminService {

    private final LibraryArticleRepository libraryArticleRepository;

    public List<AdminLibraryArticleDto> listAll() {
        return libraryArticleRepository.findAllByOrderByPublishedAtDesc().stream()
                .map(this::toDto)
                .toList();
    }

    public AdminLibraryArticleDto create(LibraryArticleRequest request) {
        LibraryArticle article = new LibraryArticle();
        applyRequest(article, request);
        return toDto(libraryArticleRepository.save(article));
    }

    public AdminLibraryArticleDto update(Long id, LibraryArticleRequest request) {
        LibraryArticle article = libraryArticleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article not found"));
        applyRequest(article, request);
        return toDto(libraryArticleRepository.save(article));
    }

    public void delete(Long id) {
        if (!libraryArticleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Article not found");
        }
        libraryArticleRepository.deleteById(id);
    }

    private void applyRequest(LibraryArticle article, LibraryArticleRequest request) {
        article.setTitle(request.getTitle());
        article.setSubtitle(request.getSubtitle());
        article.setContent(request.getContent());
        article.setImageUrl(request.getImageUrl());
        article.setPublishedAt(request.getPublishedAt());
        article.setPremium(request.isPremium());
    }

    private AdminLibraryArticleDto toDto(LibraryArticle article) {
        return new AdminLibraryArticleDto(
                article.getId(),
                article.getTitle(),
                article.getSubtitle(),
                article.getContent(),
                article.getImageUrl(),
                article.getPublishedAt(),
                article.isPremium());
    }
}
