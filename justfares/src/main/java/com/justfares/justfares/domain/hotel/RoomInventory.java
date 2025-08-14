package com.justfares.justfares.domain.hotel;

import jakarta.persistence.*;

@Entity
@Table(name = "room_inventory",
        uniqueConstraints = @UniqueConstraint(columnNames = {"room_type_id", "inventory_date"}))
public class RoomInventory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) @JoinColumn(name = "room_type_id")
    private RoomType roomType;

    @Column(name = "inventory_date", nullable = false)
    private java.time.LocalDate inventoryDate;

    private int roomsTotal;
    private int roomsAvailable;

    @Version
    private long version;

    // getters/setters
}
