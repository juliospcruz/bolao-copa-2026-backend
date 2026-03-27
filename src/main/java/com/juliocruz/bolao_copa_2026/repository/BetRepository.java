package com.juliocruz.bolao_copa_2026.repository;

import com.juliocruz.bolao_copa_2026.model.Bet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface BetRepository extends JpaRepository<Bet, Long> {

    /**
     * Busca um palpite por ID da partida.
     * Utilizado no Controller para decidir se faz um UPDATE ou um INSERT.
     * Certifique-se que na sua classe Bet.java o campo matchId seja Long.
     */
    Optional<Bet> findByMatchId(Long matchId);

    /**
     * Verifica se já existe um palpite para a partida.
     * Útil para validações rápidas.
     */
    boolean existsByMatchId(Long matchId);
}