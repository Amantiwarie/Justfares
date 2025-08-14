package com.justfares.justfares.domain.hotel;

import jakarta.persistence.*;

@Entity
@Table(name = "room_types")
public class RoomType {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) private Hotel hotel;

    // e.g., STANDARD, DELUXE, SUITE
    @Column(nullable = false) private String code;

    private int capacity;

    // getters/setters
}
