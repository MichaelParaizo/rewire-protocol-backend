package com.rewire.backend.repository;

import com.rewire.backend.model.SosAudio;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SosAudioRepository extends JpaRepository<SosAudio, Long> {

    List<SosAudio> findAllByOrderByIdAsc();
}
