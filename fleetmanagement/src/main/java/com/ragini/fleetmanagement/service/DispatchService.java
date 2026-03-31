package com.ragini.fleetmanagement.service;

import com.ragini.fleetmanagement.entity.*;
import com.ragini.fleetmanagement.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DispatchService {

    @Autowired
    private DispatchRepository dispatchRepo;

    @Autowired
    private VehicleRepository vehicleRepo;

    @Autowired
    private DriverRepository driverRepo;

    @Autowired
    private DeliveryRepository deliveryRepo;

    @Autowired
    private RouteOptimizationService routeService; // ✅ FIX

    public Dispatch autoDispatch(Long vehicleId) {

        Vehicle vehicle = vehicleRepo.findById(vehicleId).orElseThrow();

        // Get unassigned deliveries
        List<Delivery> deliveries = deliveryRepo.findAll()
                .stream()
                .filter(d -> d.getStatus() == DeliveryStatus.UNASSIGNED) // ✅ FIX
                .toList();

        // Optimize route
        List<Delivery> optimized = routeService.optimizeRoute(deliveries);

        // Update status
        for (Delivery d : optimized) {
            d.setStatus(DeliveryStatus.DISPATCHED);
        }

        deliveryRepo.saveAll(optimized);

        // Create dispatch
        Dispatch dispatch = new Dispatch();
        dispatch.setVehicle(vehicle);
        dispatch.setDeliveries(optimized);

        return dispatchRepo.save(dispatch);
    }
    public Dispatch createDispatch(Dispatch dispatch) {
        return dispatchRepo.save(dispatch);
    }
    public List<Dispatch> getAllDispatches() {
        return dispatchRepo.findAll();
    }
}