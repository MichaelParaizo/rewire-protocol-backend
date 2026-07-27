package com.rewire.backend.repository;

import com.rewire.backend.model.User;
import com.rewire.backend.model.UserProgress;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProgressRepository extends JpaRepository<UserProgress, Long> {

    Optional<UserProgress> findByUser(User user);
}
