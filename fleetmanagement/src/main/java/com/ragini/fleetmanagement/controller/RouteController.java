package com.ragini.fleetmanagement.controller;

import com.ragini.fleetmanagement.entity.Delivery;
import com.ragini.fleetmanagement.repository.DeliveryRepository;
import com.ragini.fleetmanagement.service.RouteOptimizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/route")
public class RouteController {

    @Autowired
    private DeliveryRepository deliveryRepo;

    @Autowired
    private RouteOptimizationService routeService;

    @GetMapping("/optimize")
    public List<Delivery> optimizeRoute() {

        List<Delivery> deliveries = deliveryRepo.findAll();

        return routeService.optimizeRoute(deliveries);
    }
}