package com.ragini.fleetmanagement.repository;

import com.ragini.fleetmanagement.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, Long> {
}