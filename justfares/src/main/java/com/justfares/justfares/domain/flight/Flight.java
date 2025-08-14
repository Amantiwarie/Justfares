package com.justfares.justfares.domain.flight;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "flights")
public class Flight {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String carrier; // "AI", "6E", etc.

    @Column(nullable = false)
    private String flightNumber; // "6E-1234"

    @ManyToOne(optional = false) private Airport origin;
    @ManyToOne(optional = false) private Airport destination;

    private OffsetDateTime departureTime;
    private OffsetDateTime arrivalTime;

    @Column(precision = 12, scale = 2)
    private BigDecimal baseFare;

    // getters/setters
}
