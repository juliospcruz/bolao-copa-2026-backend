package com.juliocruz.bolao_copa_2026.service;

import com.juliocruz.bolao_copa_2026.model.Match;
import com.juliocruz.bolao_copa_2026.model.Prediction;
import com.juliocruz.bolao_copa_2026.model.User;
import com.juliocruz.bolao_copa_2026.repository.PredictionRepository;
import com.juliocruz.bolao_copa_2026.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PredictionService {

    @Autowired
    private PredictionRepository predictionRepository;

    @Autowired
    private UserRepository userRepository;

    public Prediction savePrediction(Prediction prediction) {
        // Salva o palpite no banco
        return predictionRepository.save(prediction);
    }

    public void calculatePoints(Prediction p, Match actualMatch) {
        int points = 0;

        // Regra: Acerto do placar exato = 5 pontos
        if (p.getPredictedHomeScore().equals(actualMatch.getHomeScore()) &&
                p.getPredictedAwayScore().equals(actualMatch.getAwayScore())) {
            points = 5;
        }
        // Regra: Acerto apenas do vencedor ou empate = 3 pontos
        else if (Integer.signum(p.getPredictedHomeScore() - p.getPredictedAwayScore()) ==
                Integer.signum(actualMatch.getHomeScore() - actualMatch.getAwayScore())) {
            points = 3;
        }

        p.setPointsEarned(points);
        predictionRepository.save(p);

        // Atualiza o total de pontos do usuário
        User user = p.getUser();
        user.setTotalPoints(user.getTotalPoints() + points);
        userRepository.save(user);
    }
}