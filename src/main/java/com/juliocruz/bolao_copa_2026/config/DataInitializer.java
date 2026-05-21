package com.juliocruz.bolao_copa_2026.config;

import com.juliocruz.bolao_copa_2026.model.*;
import com.juliocruz.bolao_copa_2026.repository.BetRepository;
import com.juliocruz.bolao_copa_2026.repository.MatchRepository;
import com.juliocruz.bolao_copa_2026.repository.PredictionRepository;
import com.juliocruz.bolao_copa_2026.repository.TeamRepository;
import com.juliocruz.bolao_copa_2026.repository.UserRepository;
import com.juliocruz.bolao_copa_2026.service.PredictionService;
import com.juliocruz.bolao_copa_2026.repository.PredictionRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(
            TeamRepository teamRepository,
            MatchRepository matchRepository,
            UserRepository userRepository,
            BetRepository betRepository,
            PredictionRepository predictionRepository,
            PredictionService predictionService) {

        return args -> {

            // =========================
            // LIMPAR DADOS ANTIGOS
            // =========================

            predictionRepository.deleteAll();
            betRepository.deleteAll();
            matchRepository.deleteAll();
            teamRepository.deleteAll();
            userRepository.deleteAll();


            // ======================================
            // TIMES
            // ======================================

            List<Team> teams = List.of(

                    // GRUPO A
                    new Team(null, "México", "https://flagcdn.com/mx.svg", "A"),
                    new Team(null, "África do Sul", "https://flagcdn.com/za.svg", "A"),
                    new Team(null, "Coreia do Sul", "https://flagcdn.com/kr.svg", "A"),
                    new Team(null, "Tchéquia", "https://flagcdn.com/cz.svg", "A"),

                    // GRUPO B
                    new Team(null, "Canadá", "https://flagcdn.com/ca.svg", "B"),
                    new Team(null, "Suíça", "https://flagcdn.com/ch.svg", "B"),
                    new Team(null, "Qatar", "https://flagcdn.com/qa.svg", "B"),
                    new Team(null, "Bósnia", "https://flagcdn.com/ba.svg", "B"),

                    // GRUPO C
                    new Team(null, "Brasil", "https://flagcdn.com/br.svg", "C"),
                    new Team(null, "Marrocos", "https://flagcdn.com/ma.svg", "C"),
                    new Team(null, "Haiti", "https://flagcdn.com/ht.svg", "C"),
                    new Team(null, "Escócia", "https://flagcdn.com/gb-sct.svg", "C"),

                    // GRUPO D
                    new Team(null, "Estados Unidos", "https://flagcdn.com/us.svg", "D"),
                    new Team(null, "Paraguai", "https://flagcdn.com/py.svg", "D"),
                    new Team(null, "Austrália", "https://flagcdn.com/au.svg", "D"),
                    new Team(null, "Turquia", "https://flagcdn.com/tr.svg", "D"),

                    // GRUPO E
                    new Team(null, "Alemanha", "https://flagcdn.com/de.svg", "E"),
                    new Team(null, "Curaçao", "https://flagcdn.com/cw.svg", "E"),
                    new Team(null, "Costa do Marfim", "https://flagcdn.com/ci.svg", "E"),
                    new Team(null, "Equador", "https://flagcdn.com/ec.svg", "E"),

                    // GRUPO F
                    new Team(null, "Holanda", "https://flagcdn.com/nl.svg", "F"),
                    new Team(null, "Japão", "https://flagcdn.com/jp.svg", "F"),
                    new Team(null, "Tunísia", "https://flagcdn.com/tn.svg", "F"),
                    new Team(null, "Suécia", "https://flagcdn.com/se.svg", "F"),

                    // GRUPO G
                    new Team(null, "Bélgica", "https://flagcdn.com/be.svg", "G"),
                    new Team(null, "Egito", "https://flagcdn.com/eg.svg", "G"),
                    new Team(null, "Irã", "https://flagcdn.com/ir.svg", "G"),
                    new Team(null, "Nova Zelândia", "https://flagcdn.com/nz.svg", "G"),

                    // GRUPO H
                    new Team(null, "Espanha", "https://flagcdn.com/es.svg", "H"),
                    new Team(null, "Cabo Verde", "https://flagcdn.com/cv.svg", "H"),
                    new Team(null, "Arábia Saudita", "https://flagcdn.com/sa.svg", "H"),
                    new Team(null, "Uruguai", "https://flagcdn.com/uy.svg", "H"),

                    // GRUPO I
                    new Team(null, "França", "https://flagcdn.com/fr.svg", "I"),
                    new Team(null, "Senegal", "https://flagcdn.com/sn.svg", "I"),
                    new Team(null, "Noruega", "https://flagcdn.com/no.svg", "I"),
                    new Team(null, "Iraque", "https://flagcdn.com/iq.svg", "I"),

                    // GRUPO J
                    new Team(null, "Argentina", "https://flagcdn.com/ar.svg", "J"),
                    new Team(null, "Argélia", "https://flagcdn.com/dz.svg", "J"),
                    new Team(null, "Áustria", "https://flagcdn.com/at.svg", "J"),
                    new Team(null, "Jordânia", "https://flagcdn.com/jo.svg", "J"),

                    // GRUPO K
                    new Team(null, "Portugal", "https://flagcdn.com/pt.svg", "K"),
                    new Team(null, "Uzbequistão", "https://flagcdn.com/uz.svg", "K"),
                    new Team(null, "Colômbia", "https://flagcdn.com/co.svg", "K"),
                    new Team(null, "RD Congo", "https://flagcdn.com/cd.svg", "K"),

                    // GRUPO L
                    new Team(null, "Inglaterra", "https://flagcdn.com/gb-eng.svg", "L"),
                    new Team(null, "Croácia", "https://flagcdn.com/hr.svg", "L"),
                    new Team(null, "Gana", "https://flagcdn.com/gh.svg", "L"),
                    new Team(null, "Panamá", "https://flagcdn.com/pa.svg", "L")
            );

            teamRepository.saveAll(teams);

            // ======================================
            // BUSCA TIMES - COPA 2026 (TODOS OS GRUPOS)
            // ======================================

            // =========================
            // GRUPO A
            // =========================
            Team mexico = teamRepository.findByName("México").orElseThrow();
            Team coreia = teamRepository.findByName("Coreia do Sul").orElseThrow();
            Team africaSul = teamRepository.findByName("África do Sul").orElseThrow();
            Team tchequia = teamRepository.findByName("Tchéquia").orElseThrow();

            // =========================
            // GRUPO B
            // =========================
            Team canada = teamRepository.findByName("Canadá").orElseThrow();
            Team suica = teamRepository.findByName("Suíça").orElseThrow();
            Team qatar = teamRepository.findByName("Qatar").orElseThrow();
            Team bosnia = teamRepository.findByName("Bósnia").orElseThrow();

            // =========================
            // GRUPO C
            // =========================
            Team brasil = teamRepository.findByName("Brasil").orElseThrow();
            Team marrocos = teamRepository.findByName("Marrocos").orElseThrow();
            Team haiti = teamRepository.findByName("Haiti").orElseThrow();
            Team escocia = teamRepository.findByName("Escócia").orElseThrow();

            // =========================
            // GRUPO D
            // =========================
            Team eua = teamRepository.findByName("Estados Unidos").orElseThrow();
            Team paraguai = teamRepository.findByName("Paraguai").orElseThrow();
            Team australia = teamRepository.findByName("Austrália").orElseThrow();
            Team turquia = teamRepository.findByName("Turquia").orElseThrow();

            // =========================
            // GRUPO E
            // =========================
            Team alemanha = teamRepository.findByName("Alemanha").orElseThrow();
            Team equador = teamRepository.findByName("Equador").orElseThrow();
            Team costaMarfim = teamRepository.findByName("Costa do Marfim").orElseThrow();
            Team curacao = teamRepository.findByName("Curaçao").orElseThrow();

            // =========================
            // GRUPO F
            // =========================
            Team holanda = teamRepository.findByName("Holanda").orElseThrow();
            Team japao = teamRepository.findByName("Japão").orElseThrow();
            Team tunisia = teamRepository.findByName("Tunísia").orElseThrow();
            Team suecia = teamRepository.findByName("Suécia").orElseThrow();

            // =========================
            // GRUPO G
            // =========================
            Team belgica = teamRepository.findByName("Bélgica").orElseThrow();
            Team egito = teamRepository.findByName("Egito").orElseThrow();
            Team ira = teamRepository.findByName("Irã").orElseThrow();
            Team novaZelandia = teamRepository.findByName("Nova Zelândia").orElseThrow();

            // =========================
            // GRUPO H
            // =========================
            Team espanha = teamRepository.findByName("Espanha").orElseThrow();
            Team uruguai = teamRepository.findByName("Uruguai").orElseThrow();
            Team caboVerde = teamRepository.findByName("Cabo Verde").orElseThrow();
            Team arabiaSaudita = teamRepository.findByName("Arábia Saudita").orElseThrow();

            // =========================
            // GRUPO I
            // =========================
            Team franca = teamRepository.findByName("França").orElseThrow();
            Team senegal = teamRepository.findByName("Senegal").orElseThrow();
            Team noruega = teamRepository.findByName("Noruega").orElseThrow();
            Team iraque = teamRepository.findByName("Iraque").orElseThrow();

            // =========================
            // GRUPO J
            // =========================
            Team argentina = teamRepository.findByName("Argentina").orElseThrow();
            Team argelia = teamRepository.findByName("Argélia").orElseThrow();
            Team austria = teamRepository.findByName("Áustria").orElseThrow();
            Team jordania = teamRepository.findByName("Jordânia").orElseThrow();

            // =========================
            // GRUPO K
            // =========================
            Team portugal = teamRepository.findByName("Portugal").orElseThrow();
            Team uzbequistao = teamRepository.findByName("Uzbequistão").orElseThrow();
            Team colombia = teamRepository.findByName("Colômbia").orElseThrow();
            Team congo = teamRepository.findByName("RD Congo").orElseThrow();

            // =========================
            // GRUPO L
            // =========================
            Team inglaterra = teamRepository.findByName("Inglaterra").orElseThrow();
            Team croacia = teamRepository.findByName("Croácia").orElseThrow();
            Team gana = teamRepository.findByName("Gana").orElseThrow();
            Team panama = teamRepository.findByName("Panamá").orElseThrow();

            // ======================================
            // USUÁRIO TESTE
            // ======================================

            User julio = new User();

            julio.setName("Júlio César");
            julio.setEmail("julio@teste.com");
            julio.setPassword("123456");
            julio.setTotalPoints(0);

            userRepository.save(julio);

            // ======================================
// JOGOS DA FASE DE GRUPOS - COPA 2026
// ======================================

List<Match> matches = new ArrayList<>();

// =======================================================
// GRUPO A
// =======================================================
matches.add(criarJogo(mexico, coreia, "Estádio Azteca", "Cidade do México",
        LocalDateTime.of(2026, 6, 11, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(africaSul, tchequia, "BC Place", "Vancouver",
        LocalDateTime.of(2026, 6, 11, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(mexico, africaSul, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 15, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(coreia, tchequia, "AT&T Stadium", "Dallas",
        LocalDateTime.of(2026, 6, 15, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(mexico, tchequia, "NRG Stadium", "Houston",
        LocalDateTime.of(2026, 6, 19, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(coreia, africaSul, "Lumen Field", "Seattle",
        LocalDateTime.of(2026, 6, 19, 21, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO B
// =======================================================
matches.add(criarJogo(canada, suica, "BMO Field", "Toronto",
        LocalDateTime.of(2026, 6, 12, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(qatar, bosnia, "Levi's Stadium", "San Francisco",
        LocalDateTime.of(2026, 6, 12, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(canada, qatar, "Gillette Stadium", "Boston",
        LocalDateTime.of(2026, 6, 16, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(suica, bosnia, "Mercedes-Benz Stadium", "Atlanta",
        LocalDateTime.of(2026, 6, 16, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(canada, bosnia, "Hard Rock Stadium", "Miami",
        LocalDateTime.of(2026, 6, 20, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(suica, qatar, "Arrowhead Stadium", "Kansas City",
        LocalDateTime.of(2026, 6, 20, 21, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO C
// =======================================================
matches.add(criarJogo(brasil, escocia, "Estádio Azteca", "Cidade do México",
        LocalDateTime.of(2026, 6, 11, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(marrocos, haiti, "BC Place", "Vancouver",
        LocalDateTime.of(2026, 6, 12, 16, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(brasil, haiti, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 16, 22, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(escocia, marrocos, "AT&T Stadium", "Dallas",
        LocalDateTime.of(2026, 6, 17, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(brasil, marrocos, "Hard Rock Stadium", "Miami",
        LocalDateTime.of(2026, 6, 22, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(escocia, haiti, "Lumen Field", "Seattle",
        LocalDateTime.of(2026, 6, 22, 18, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO D
// =======================================================
matches.add(criarJogo(eua, paraguai, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 13, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(australia, turquia, "AT&T Stadium", "Dallas",
        LocalDateTime.of(2026, 6, 13, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(eua, australia, "NRG Stadium", "Houston",
        LocalDateTime.of(2026, 6, 17, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(paraguai, turquia, "Gillette Stadium", "Boston",
        LocalDateTime.of(2026, 6, 17, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(eua, turquia, "Mercedes-Benz Stadium", "Atlanta",
        LocalDateTime.of(2026, 6, 21, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(paraguai, australia, "BMO Field", "Toronto",
        LocalDateTime.of(2026, 6, 21, 21, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO E
// =======================================================
matches.add(criarJogo(alemanha, equador, "Levi's Stadium", "San Francisco",
        LocalDateTime.of(2026, 6, 14, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(costaMarfim, curacao, "BC Place", "Vancouver",
        LocalDateTime.of(2026, 6, 14, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(alemanha, costaMarfim, "Mercedes-Benz Stadium", "Atlanta",
        LocalDateTime.of(2026, 6, 18, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(equador, curacao, "NRG Stadium", "Houston",
        LocalDateTime.of(2026, 6, 18, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(alemanha, curacao, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 22, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(equador, costaMarfim, "Gillette Stadium", "Boston",
        LocalDateTime.of(2026, 6, 22, 21, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO F
// =======================================================
matches.add(criarJogo(holanda, japao, "AT&T Stadium", "Dallas",
        LocalDateTime.of(2026, 6, 15, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(tunisia, suecia, "BMO Field", "Toronto",
        LocalDateTime.of(2026, 6, 15, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(holanda, tunisia, "Hard Rock Stadium", "Miami",
        LocalDateTime.of(2026, 6, 19, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(japao, suecia, "Levi's Stadium", "San Francisco",
        LocalDateTime.of(2026, 6, 19, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(holanda, suecia, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 23, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(japao, tunisia, "Mercedes-Benz Stadium", "Atlanta",
        LocalDateTime.of(2026, 6, 23, 21, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO G
// =======================================================
matches.add(criarJogo(belgica, ira, "NRG Stadium", "Houston",
        LocalDateTime.of(2026, 6, 16, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(egito, novaZelandia, "Gillette Stadium", "Boston",
        LocalDateTime.of(2026, 6, 16, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(belgica, egito, "AT&T Stadium", "Dallas",
        LocalDateTime.of(2026, 6, 20, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(ira, novaZelandia, "BMO Field", "Toronto",
        LocalDateTime.of(2026, 6, 20, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(belgica, novaZelandia, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 24, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(ira, egito, "Levi's Stadium", "San Francisco",
        LocalDateTime.of(2026, 6, 24, 21, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO H
// =======================================================
matches.add(criarJogo(espanha, uruguai, "Mercedes-Benz Stadium", "Atlanta",
        LocalDateTime.of(2026, 6, 17, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(caboVerde, arabiaSaudita, "NRG Stadium", "Houston",
        LocalDateTime.of(2026, 6, 17, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(espanha, caboVerde, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 21, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(uruguai, arabiaSaudita, "BMO Field", "Toronto",
        LocalDateTime.of(2026, 6, 21, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(espanha, arabiaSaudita, "Gillette Stadium", "Boston",
        LocalDateTime.of(2026, 6, 25, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(uruguai, caboVerde, "AT&T Stadium", "Dallas",
        LocalDateTime.of(2026, 6, 25, 21, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO I
// =======================================================
matches.add(criarJogo(franca, senegal, "Levi's Stadium", "San Francisco",
        LocalDateTime.of(2026, 6, 18, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(noruega, iraque, "Hard Rock Stadium", "Miami",
        LocalDateTime.of(2026, 6, 18, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(franca, noruega, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 22, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(senegal, iraque, "NRG Stadium", "Houston",
        LocalDateTime.of(2026, 6, 22, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(franca, iraque, "BMO Field", "Toronto",
        LocalDateTime.of(2026, 6, 26, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(senegal, noruega, "Gillette Stadium", "Boston",
        LocalDateTime.of(2026, 6, 26, 21, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO J
// =======================================================
matches.add(criarJogo(argentina, austria, "AT&T Stadium", "Dallas",
        LocalDateTime.of(2026, 6, 19, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(argelia, jordania, "Mercedes-Benz Stadium", "Atlanta",
        LocalDateTime.of(2026, 6, 19, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(argentina, argelia, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 23, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(austria, jordania, "NRG Stadium", "Houston",
        LocalDateTime.of(2026, 6, 23, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(argentina, jordania, "BMO Field", "Toronto",
        LocalDateTime.of(2026, 6, 27, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(austria, argelia, "Gillette Stadium", "Boston",
        LocalDateTime.of(2026, 6, 27, 21, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO K
// =======================================================
matches.add(criarJogo(portugal, colombia, "Levi's Stadium", "San Francisco",
        LocalDateTime.of(2026, 6, 20, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(uzbequistao, congo, "BC Place", "Vancouver",
        LocalDateTime.of(2026, 6, 20, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(portugal, uzbequistao, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 24, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(colombia, congo, "AT&T Stadium", "Dallas",
        LocalDateTime.of(2026, 6, 24, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(portugal, congo, "NRG Stadium", "Houston",
        LocalDateTime.of(2026, 6, 28, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(colombia, uzbequistao, "Mercedes-Benz Stadium", "Atlanta",
        LocalDateTime.of(2026, 6, 28, 21, 0), Phase.GROUP_STAGE));


// =======================================================
// GRUPO L
// =======================================================
matches.add(criarJogo(inglaterra, croacia, "Gillette Stadium", "Boston",
        LocalDateTime.of(2026, 6, 21, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(gana, panama, "BMO Field", "Toronto",
        LocalDateTime.of(2026, 6, 21, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(inglaterra, gana, "SoFi Stadium", "Los Angeles",
        LocalDateTime.of(2026, 6, 25, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(croacia, panama, "NRG Stadium", "Houston",
        LocalDateTime.of(2026, 6, 25, 21, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(inglaterra, panama, "Mercedes-Benz Stadium", "Atlanta",
        LocalDateTime.of(2026, 6, 29, 18, 0), Phase.GROUP_STAGE));

matches.add(criarJogo(croacia, gana, "AT&T Stadium", "Dallas",
        LocalDateTime.of(2026, 6, 29, 21, 0), Phase.GROUP_STAGE));
            // ======================================
            // SALVAR JOGOS
            // ======================================

            matchRepository.saveAll(matches);

            // ======================================
            // PALPITE TESTE
            // ======================================

            Match jogoTeste = matches.get(0);

            Prediction palpite = new Prediction();

            palpite.setUser(julio);
            palpite.setMatch(jogoTeste);

            palpite.setPredictedHomeScore(2);
            palpite.setPredictedAwayScore(1);

            predictionRepository.save(palpite);

            System.out.println("Banco populado com TODOS os jogos!");
                    };
                }

    // ======================================
    // MÉTODO AUXILIAR
    // ======================================

    private Match criarJogo(
            Team casa,
            Team fora,
            String estadio,
            String cidade,
            LocalDateTime data,
            Phase fase
    ) {

        Match match = new Match();

        match.setHomeTeam(casa);
        match.setAwayTeam(fora);

        match.setStadium(estadio);
        match.setCity(cidade);

        match.setMatchDate(data);
        match.setPhase(fase);

        match.setHomeScore(null);
        match.setAwayScore(null);

        return match;
    }
}