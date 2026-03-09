package com.juliocruz.bolao_copa_2026.model;

/**
 * Enum que define as fases da Copa do Mundo.
 * Não precisa de @Entity nem de banco de dados próprio,
 * pois é um tipo fixo.
 */
public enum Phase {
    GROUP_STAGE,
    ROUND_OF_32,
    ROUND_OF_16,
    QUARTER_FINALS,
    SEMI_FINALS,
    THIRD_PLACE,
    FINAL
}