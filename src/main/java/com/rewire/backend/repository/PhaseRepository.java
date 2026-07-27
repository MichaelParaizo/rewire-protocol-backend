package com.rewire.backend.repository;

import com.rewire.backend.model.Phase;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhaseRepository extends JpaRepository<Phase, Long> {

    List<Phase> findAllByOrderByOrderIndexAsc();
}
