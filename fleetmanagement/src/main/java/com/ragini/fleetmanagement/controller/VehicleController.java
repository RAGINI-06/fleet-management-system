package com.ragini.fleetmanagement.controller;

import com.ragini.fleetmanagement.entity.Vehicle;
import com.ragini.fleetmanagement.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService service;

    // TEST API (optional)
    @GetMapping("/test")
    public String home() {
        return "Vehicle API working 🚀";
    }

    // CREATE
    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return service.saveVehicle(vehicle);
    }

    // READ ALL
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return service.getAllVehicles();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Vehicle getVehicle(@PathVariable Long id) {
        return service.getVehicleById(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteVehicle(@PathVariable Long id) {
        service.deleteVehicle(id);
        return "Vehicle deleted successfully";
    }
}