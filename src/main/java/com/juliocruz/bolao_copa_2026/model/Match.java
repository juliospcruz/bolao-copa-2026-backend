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
@ToString
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Time da casa
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "home_team_id")
    private Team homeTeam;

    // Time visitante
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "away_team_id")
    private Team awayTeam;

    // Gols time da casa
    @Column(name = "home_score")
    private Integer homeScore;

    // Gols time visitante
    @Column(name = "away_score")
    private Integer awayScore;

    // Data e horário da partida
    @Column(name = "match_date", nullable = false)
    private LocalDateTime matchDate;

    // Estádio
    @Column(name = "stadium")
    private String stadium;

    // Cidade da partida
    @Column(name = "city")
    private String city;

    // Fase do campeonato
    @Enumerated(EnumType.STRING)
    @Column(name = "phase")
    private Phase phase;
}