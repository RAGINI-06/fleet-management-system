package com.ragini.fleetmanagement.controller;

import com.ragini.fleetmanagement.entity.Driver;
import com.ragini.fleetmanagement.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    @Autowired
    private DriverService service;

    // TEST
    @GetMapping("/test")
    public String test() {
        return "Driver API working 🚀";
    }

    // CREATE
    @PostMapping
    public Driver addDriver(@RequestBody Driver driver) {
        return service.saveDriver(driver);
    }

    // READ ALL
    @GetMapping
    public List<Driver> getAllDrivers() {
        return service.getAllDrivers();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Driver getDriver(@PathVariable Long id) {
        return service.getDriverById(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteDriver(@PathVariable Long id) {
        service.deleteDriver(id);
        return "Driver deleted successfully";
    }
}