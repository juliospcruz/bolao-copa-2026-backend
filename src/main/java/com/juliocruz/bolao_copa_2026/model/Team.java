package com.juliocruz.bolao_copa_2026.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "teams")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString // Ajuda a debugar no console do IntelliJ
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "flag_url") // Garante o mapeamento correto da coluna no banco
    private String flagUrl;

    @Column(name = "group_letter", length = 1)
    private String groupLetter;
}