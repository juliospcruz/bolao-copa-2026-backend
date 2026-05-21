package com.juliocruz.bolao_copa_2026.controller;

import com.juliocruz.bolao_copa_2026.model.Match;
import com.juliocruz.bolao_copa_2026.repository.MatchRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@CrossOrigin(origins = "http://localhost:4200")
public class MatchController {

    @Autowired
    private MatchRepository matchRepository;

    // =========================
    // LISTAR TODOS OS JOGOS
    // =========================

    @GetMapping
    public ResponseEntity<List<Match>> getAllMatches() {

        try {

            // Busca ordenada por data
            List<Match> matches = matchRepository.findAllByOrderByMatchDateAsc();

            // Retorna lista vazia ao invés de 204
            return ResponseEntity.ok(matches);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }

    // =========================
    // BUSCAR JOGO POR ID
    // =========================

    @GetMapping("/{id}")
    public ResponseEntity<Match> getMatchById(@PathVariable Long id) {

        return matchRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =========================
    // CRIAR JOGO
    // =========================

    @PostMapping
    public ResponseEntity<Match> createMatch(@RequestBody Match match) {

        Match savedMatch = matchRepository.save(match);

        return ResponseEntity.ok(savedMatch);
    }

    // =========================
    // ATUALIZAR JOGO
    // =========================

    @PutMapping("/{id}")
    public ResponseEntity<Match> updateMatch(
            @PathVariable Long id,
            @RequestBody Match matchDetails
    ) {

        return matchRepository.findById(id)
                .map(match -> {

                    match.setHomeTeam(matchDetails.getHomeTeam());
                    match.setAwayTeam(matchDetails.getAwayTeam());

                    match.setHomeScore(matchDetails.getHomeScore());
                    match.setAwayScore(matchDetails.getAwayScore());

                    match.setMatchDate(matchDetails.getMatchDate());

                    match.setStadium(matchDetails.getStadium());
                    match.setCity(matchDetails.getCity());

                    match.setPhase(matchDetails.getPhase());

                    Match updatedMatch = matchRepository.save(match);

                    return ResponseEntity.ok(updatedMatch);

                })
                .orElse(ResponseEntity.notFound().build());
    }

    // =========================
    // DELETAR JOGO
    // =========================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMatch(@PathVariable Long id) {

        if (!matchRepository.existsById(id)) {

            return ResponseEntity.notFound().build();
        }

        matchRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}