package com.juliocruz.bolao_copa_2026.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "matches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString // Adicionado para facilitar o debug no console do IntelliJ
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "home_team_id")
    private Team homeTeam;

    @ManyToOne
    @JoinColumn(name = "away_team_id")
    private Team awayTeam;

    @Column(name = "home_score")
    private Integer homeScore;

    @Column(name = "away_score")
    private Integer awayScore;

    // Sincronizado com a coluna match_date do PostgreSQL
    @Column(name = "match_date", nullable = false)
    private LocalDateTime matchDate;

    // Sincronizado com a coluna stadium do PostgreSQL
    @Column(name = "stadium")
    private String stadium;

    @Enumerated(EnumType.STRING)
    @Column(name = "phase")
    private Phase phase;
}