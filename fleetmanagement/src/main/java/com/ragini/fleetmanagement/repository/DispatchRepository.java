package com.ragini.fleetmanagement.repository;

import com.ragini.fleetmanagement.entity.Dispatch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DispatchRepository extends JpaRepository<Dispatch, Long> {
}