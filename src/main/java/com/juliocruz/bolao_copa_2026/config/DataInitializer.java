package com.juliocruz.bolao_copa_2026.config;

import com.juliocruz.bolao_copa_2026.model.*;
import com.juliocruz.bolao_copa_2026.repository.*;
import com.juliocruz.bolao_copa_2026.service.PredictionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(
            TeamRepository teamRepository,
            MatchRepository matchRepository,
            UserRepository userRepository,
            PredictionService predictionService) {
        return args -> {
            // 1. Criar Times se não existirem
            if (teamRepository.count() == 0) {
                Team brasil = teamRepository.save(new Team(null, "Brasil", "https://flagcdn.com/br.svg", "A"));
                Team argentina = teamRepository.save(new Team(null, "Argentina", "https://flagcdn.com/ar.svg", "B"));

                // 2. Criar um Usuário de teste (Você!)
                User julio = new User();
                julio.setName("Júlio César");
                julio.setEmail("julio@teste.com");
                julio.setPassword("123456");
                julio.setTotalPoints(0);
                userRepository.save(julio);

                // 3. Criar uma Partida que já aconteceu (para testar pontos)
                Match jogoPassado = new Match();
                jogoPassado.setHomeTeam(brasil);
                jogoPassado.setAwayTeam(argentina);
                jogoPassado.setHomeScore(2); // Resultado Real: 2
                jogoPassado.setAwayScore(1); // Resultado Real: 1
                jogoPassado.setMatchDate(LocalDateTime.now().minusDays(1));
                jogoPassado.setPhase(Phase.GROUP_STAGE);
                matchRepository.save(jogoPassado);

                // 4. Criar um Palpite certeiro do Júlio
                Prediction palpite = new Prediction();
                palpite.setUser(julio);
                palpite.setMatch(jogoPassado);
                palpite.setPredictedHomeScore(2); // Palpite: 2
                palpite.setPredictedAwayScore(1); // Palpite: 1

                // 5. Usar o Service para calcular os pontos automaticamente
                predictionService.calculatePoints(palpite, jogoPassado);

                System.out.println("Teste concluído: Usuário criado e 5 pontos atribuídos por palpite certeiro!");
            }
        };
    }
}