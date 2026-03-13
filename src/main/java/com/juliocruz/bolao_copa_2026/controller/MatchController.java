package com.juliocruz.bolao_copa_2026.controller;

import com.juliocruz.bolao_copa_2026.model.Match;
import com.juliocruz.bolao_copa_2026.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@CrossOrigin(origins = "http://localhost:4200") // Permite que o Angular acesse
public class MatchController {

    @Autowired
    private MatchRepository matchRepository;

    @GetMapping
    public ResponseEntity<List<Match>> getAllMatches() {
        try {
            List<Match> matches = matchRepository.findAll();
            return ResponseEntity.ok(matches);
        } catch (Exception e) {
            e.printStackTrace(); // Ver erro no console do IntelliJ em caso de 500
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<Match> createMatch(@RequestBody Match match) {
        return ResponseEntity.ok(matchRepository.save(match));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Match> updateMatch(@PathVariable Long id, @RequestBody Match matchDetails) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado com o id: " + id));

        match.setHomeScore(matchDetails.getHomeScore());
        match.setAwayScore(matchDetails.getAwayScore());
        match.setMatchDate(matchDetails.getMatchDate());
        match.setStadium(matchDetails.getStadium());
        match.setPhase(matchDetails.getPhase());

        return ResponseEntity.ok(matchRepository.save(match));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMatch(@PathVariable Long id) {
        matchRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}