package com.juliocruz.bolao_copa_2026.controller;

import com.juliocruz.bolao_copa_2026.model.Match;
import com.juliocruz.bolao_copa_2026.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    @Autowired
    private MatchRepository matchRepository;

    @GetMapping
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }
}