package com.ragini.fleetmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
@Data
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;

    private double latitude;
    private double longitude;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus status; // PENDING, DELIVERED

    // 🔥 RELATIONSHIP
    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;
}