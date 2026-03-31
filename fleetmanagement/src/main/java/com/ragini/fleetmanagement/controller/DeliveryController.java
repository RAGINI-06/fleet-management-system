package com.ragini.fleetmanagement.controller;

import com.ragini.fleetmanagement.entity.Delivery;
import com.ragini.fleetmanagement.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/deliveries")
public class DeliveryController {

    @Autowired
    private DeliveryService service;

    // TEST
    @GetMapping("/test")
    public String test() {
        return "Delivery API working 🚀";
    }

    // CREATE
    @PostMapping
    public Delivery addDelivery(@RequestBody Delivery delivery) {
        return service.saveDelivery(delivery);
    }

    // READ ALL
    @GetMapping
    public List<Delivery> getAllDeliveries() {
        return service.getAllDeliveries();
    }
}