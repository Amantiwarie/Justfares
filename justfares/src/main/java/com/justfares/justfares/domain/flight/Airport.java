package com.justfares.justfares.domain.flight;

import jakarta.persistence.*;

@Entity
@Table(name = "airports")
public class Airport {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 3, unique = true, nullable = false)
    private String iata; // e.g., DEL, BOM

    @Column(nullable = false)
    private String city;

    private String name;

    // getters/setters
}
