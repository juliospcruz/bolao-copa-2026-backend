package com.juliocruz.bolao_copa_2026.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "teams")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String flagUrl;

    @Column(name = "group_letter", length = 1)
    private String groupLetter; // Ex: A, B, C...
}