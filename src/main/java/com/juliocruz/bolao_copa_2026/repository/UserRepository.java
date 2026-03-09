package com.juliocruz.bolao_copa_2026.repository;

import com.juliocruz.bolao_copa_2026.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
}
