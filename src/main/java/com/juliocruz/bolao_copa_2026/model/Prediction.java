package com.juliocruz.bolao_copa_2026.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "predictions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Prediction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "match_id", nullable = false)
    private Match match;

    @Min(0)
    private Integer predictedHomeScore;

    @Min(0)
    private Integer predictedAwayScore;

    // Pontos ganhos especificamente neste palpite
    private Integer pointsEarned = 0;

    private LocalDateTime createdAt = LocalDateTime.now();
}