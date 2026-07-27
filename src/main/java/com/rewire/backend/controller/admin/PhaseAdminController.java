package com.rewire.backend.controller.admin;

import com.rewire.backend.dto.PhaseDto;
import com.rewire.backend.dto.PhaseRequest;
import com.rewire.backend.service.PhaseAdminService;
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
@RequestMapping("/api/admin/phases")
@RequiredArgsConstructor
public class PhaseAdminController {

    private final PhaseAdminService phaseAdminService;

    @GetMapping
    public List<PhaseDto> list() {
        return phaseAdminService.listAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PhaseDto create(@Valid @RequestBody PhaseRequest request) {
        return phaseAdminService.create(request);
    }

    @PutMapping("/{id}")
    public PhaseDto update(@PathVariable Long id, @Valid @RequestBody PhaseRequest request) {
        return phaseAdminService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        phaseAdminService.delete(id);
    }
}
