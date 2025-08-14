package com.justfares.justfares.domain.booking;

import com.justfares.justfares.domain.user.User;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) private User user;

    @Enumerated(EnumType.STRING)
    private BookingType type; // FLIGHT or HOTEL

    @Enumerated(EnumType.STRING)
    private BookingStatus status; // PENDING, CONFIRMED, CANCELLED

    @Column(precision = 12, scale = 2)
    private BigDecimal totalAmount;

    private OffsetDateTime createdAt = OffsetDateTime.now();

    // getters/setters

    public enum BookingType { FLIGHT, HOTEL }
    public enum BookingStatus { PENDING, CONFIRMED, CANCELLED }
}
