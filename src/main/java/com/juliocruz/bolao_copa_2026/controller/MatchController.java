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

    @GetMapping
    public ResponseEntity<List<Match>> getAllMatches() {
        try {
            // Busca os confrontos ordenados por data diretamente no banco
            List<Match> matches = matchRepository.findAllByOrderByMatchDateAsc();

            if (matches.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(matches);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<Match> createMatch(@RequestBody Match match) {
        return ResponseEntity.ok(matchRepository.save(match));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Match> updateMatch(@PathVariable Long id, @RequestBody Match matchDetails) {
        return matchRepository.findById(id)
                .map(match -> {
                    match.setHomeScore(matchDetails.getHomeScore());
                    match.setAwayScore(matchDetails.getAwayScore());
                    match.setMatchDate(matchDetails.getMatchDate());
                    match.setStadium(matchDetails.getStadium());
                    match.setPhase(matchDetails.getPhase());
                    return ResponseEntity.ok(matchRepository.save(match));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMatch(@PathVariable Long id) {
        if (!matchRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        matchRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}