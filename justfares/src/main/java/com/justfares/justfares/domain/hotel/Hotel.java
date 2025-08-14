package com.justfares.justfares.domain.hotel;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "hotels")
public class Hotel {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) private String name;
    @Column(nullable = false) private String city;
    private String address;

    @Column(precision = 12, scale = 2)
    private BigDecimal baseNightlyRate;

    // getters/setters
}
