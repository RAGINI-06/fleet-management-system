
package com.ragini.fleetmanagement.entity;

import jakarta.persistence.*;
        import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numberPlate;

    private int capacity;

    private String status; // AVAILABLE, IN_USE, MAINTENANCE

    private LocalDate lastMaintenanceDate;
}