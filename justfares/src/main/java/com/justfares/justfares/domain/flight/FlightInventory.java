package com.justfares.justfares.domain.flight;

import jakarta.persistence.*;

@Entity
@Table(name = "flight_inventory",
        uniqueConstraints = @UniqueConstraint(columnNames = {"flight_id", "inventory_date"}))
public class FlightInventory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) private Flight flight;

    @Column(name = "inventory_date", nullable = false)
    private java.time.LocalDate inventoryDate;

    private int seatsTotal;
    private int seatsAvailable;

    @Version
    private long version; // optimistic locking

    // getters/setters
}
