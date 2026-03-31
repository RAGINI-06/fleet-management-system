package com.ragini.fleetmanagement.service;

import com.ragini.fleetmanagement.entity.Vehicle;
import com.ragini.fleetmanagement.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository repository;

    public Vehicle saveVehicle(Vehicle vehicle) {
        return repository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return repository.findAll();
    }

    public Vehicle getVehicleById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteVehicle(Long id) {
        repository.deleteById(id);
    }
}