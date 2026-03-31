package com.ragini.fleetmanagement.service;

import com.ragini.fleetmanagement.entity.Driver;
import com.ragini.fleetmanagement.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    @Autowired
    private DriverRepository repository;

    public Driver saveDriver(Driver driver) {
        return repository.save(driver);
    }

    public List<Driver> getAllDrivers() {
        return repository.findAll();
    }

    public Driver getDriverById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteDriver(Long id) {
        repository.deleteById(id);
    }
}
