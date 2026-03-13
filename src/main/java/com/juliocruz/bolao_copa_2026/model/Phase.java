package com.juliocruz.bolao_copa_2026.model;

/**
 * Enum que define as fases da Copa do Mundo 2026.
 */
public enum Phase {
    GROUP_STAGE("Fase de Grupos"),
    ROUND_OF_32("Dezesseis-avos de Final"),
    ROUND_OF_16("Oitavas de Final"),
    QUARTER_FINALS("Quartas de Final"),
    SEMI_FINALS("Semifinal"),
    THIRD_PLACE("Disputa de 3º Lugar"),
    FINAL("Final");

    private final String description;

    // Construtor do Enum
    Phase(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}