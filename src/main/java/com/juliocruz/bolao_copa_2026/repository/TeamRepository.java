package com.juliocruz.bolao_copa_2026.repository;

import com.juliocruz.bolao_copa_2026.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    // Ao estender JpaRepository, o Spring já cria para você métodos como:
    // save(), findAll(), findById(), deleteById(), etc.
}