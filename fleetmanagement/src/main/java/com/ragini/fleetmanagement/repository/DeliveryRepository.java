package com.ragini.fleetmanagement.repository;

import com.ragini.fleetmanagement.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
}