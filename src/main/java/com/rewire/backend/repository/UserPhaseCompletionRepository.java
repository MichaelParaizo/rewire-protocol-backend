package com.rewire.backend.repository;

import com.rewire.backend.model.Phase;
import com.rewire.backend.model.User;
import com.rewire.backend.model.UserPhaseCompletion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserPhaseCompletionRepository extends JpaRepository<UserPhaseCompletion, Long> {

    boolean existsByUserAndPhase(User user, Phase phase);
}
