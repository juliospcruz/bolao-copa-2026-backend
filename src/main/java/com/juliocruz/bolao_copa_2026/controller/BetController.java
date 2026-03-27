package com.juliocruz.bolao_copa_2026.controller;

import com.juliocruz.bolao_copa_2026.model.Bet;
import com.juliocruz.bolao_copa_2026.repository.BetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bets")
// Importante:Origins "*" ajuda a testar se o problema for bloqueio de navegador
@CrossOrigin(origins = "http://localhost:4200")
public class BetController {

    @Autowired
    private BetRepository betRepository;

    /**
     * GET: Recupera todos os palpites do banco de dados.
     * RESOLVE O ERRO 405: Permite que o Angular busque os dados para "dourar" os cards.
     */
    @GetMapping
    public List<Bet> getAllBets() {
        return betRepository.findAll();
    }

    /**
     * POST: Salva ou Atualiza um palpite.
     * Garante que não existam dois palpites para a mesma partida (matchId).
     */
    @PostMapping
    public ResponseEntity<Bet> saveBet(@RequestBody Bet bet) {
        // Validação Fail-Fast
        if (bet.getMatchId() == null || bet.getHomeScore() == null || bet.getAwayScore() == null) {
            return ResponseEntity.badRequest().build();
        }

        return betRepository.findByMatchId(bet.getMatchId())
                .map(existingBet -> {
                    // Se já existe, apenas atualiza os scores (Update)
                    existingBet.setHomeScore(bet.getHomeScore());
                    existingBet.setAwayScore(bet.getAwayScore());
                    return ResponseEntity.ok(betRepository.save(existingBet));
                })
                .orElseGet(() -> {
                    // Se não existe, cria um novo (Insert)
                    return ResponseEntity.ok(betRepository.save(bet));
                });
    }

    /**
     * GET: Busca palpite por ID da partida (Útil para carregar o modal com o valor antigo)
     */
    @GetMapping("/match/{matchId}")
    public ResponseEntity<Bet> getBetByMatch(@PathVariable Long matchId) {
        return betRepository.findByMatchId(matchId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE: Remove um palpite
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBet(@PathVariable Long id) {
        return betRepository.findById(id)
                .map(bet -> {
                    betRepository.delete(bet);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}