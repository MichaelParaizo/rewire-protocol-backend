package com.rewire.backend.repository;

import com.rewire.backend.model.SosPrompt;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SosPromptRepository extends JpaRepository<SosPrompt, Long> {

    List<SosPrompt> findAllByOrderByPromptNumberAsc();
}
