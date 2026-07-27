package com.rewire.backend.controller.admin;

import com.rewire.backend.dto.AdminLibraryArticleDto;
import com.rewire.backend.dto.LibraryArticleRequest;
import com.rewire.backend.service.LibraryArticleAdminService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/library")
@RequiredArgsConstructor
public class LibraryArticleAdminController {

    private final LibraryArticleAdminService libraryArticleAdminService;

    @GetMapping
    public List<AdminLibraryArticleDto> list() {
        return libraryArticleAdminService.listAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdminLibraryArticleDto create(@Valid @RequestBody LibraryArticleRequest request) {
        return libraryArticleAdminService.create(request);
    }

    @PutMapping("/{id}")
    public AdminLibraryArticleDto update(@PathVariable Long id, @Valid @RequestBody LibraryArticleRequest request) {
        return libraryArticleAdminService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        libraryArticleAdminService.delete(id);
    }
}
