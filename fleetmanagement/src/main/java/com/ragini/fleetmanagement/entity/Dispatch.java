package com.ragini.fleetmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
public class Dispatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    // One vehicle per dispatch
    @ManyToOne
    private Vehicle vehicle;

    // One driver per dispatch
    @ManyToOne
    private Driver driver;

    // Multiple deliveries per dispatch 🔥
    @OneToMany
    private List<Delivery> deliveries;
}