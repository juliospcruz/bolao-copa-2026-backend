package com.juliocruz.bolao_copa_2026.repository;

import com.juliocruz.bolao_copa_2026.model.Team;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {

    // Buscar time pelo nome
    Optional<Team> findByName(String name);

}