package com.rewire.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private int currentStreak = 0;

    @Column(nullable = false)
    private int longestStreak = 0;

    @Column(nullable = false)
    private double hoursCompleted = 0;

    @Column(nullable = false)
    private int chaptersRead = 0;

    @Column(nullable = false)
    private int sosUsedCount = 0;

    private LocalDateTime lastActivityAt;

    // Momento em que o usuario iniciou o protocolo de 72h. Nulo ate ele
    // chamar POST /progress/protocol/start. A partir daqui, a hora atual
    // do protocolo e calculada (agora - protocolStartedAt), nao guardada.
    private LocalDateTime protocolStartedAt;
}
