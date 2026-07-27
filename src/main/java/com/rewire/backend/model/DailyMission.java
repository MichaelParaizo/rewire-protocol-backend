package com.rewire.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Preparada para a futura feature de missoes diarias.
 * Tabela e criada agora, mas repository/service/controller ficam para depois.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DailyMission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    // Texto livre por enquanto (ex: "MEDITATION", "READING"...).
    // Pode virar um enum quando a feature de missoes for desenhada de fato.
    @Column(nullable = false)
    private String missionType;

    @Column(nullable = false)
    private boolean isPremium = false;

    @Column(nullable = false)
    private boolean active = true;
}
