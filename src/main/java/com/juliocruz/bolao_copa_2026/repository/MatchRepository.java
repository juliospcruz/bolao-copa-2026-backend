package com.juliocruz.bolao_copa_2026.repository;

import com.juliocruz.bolao_copa_2026.model.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {

    // Este método fará o Hibernate gerar um: SELECT * FROM matches ORDER BY match_date ASC
    List<Match> findAllByOrderByMatchDateAsc();
}