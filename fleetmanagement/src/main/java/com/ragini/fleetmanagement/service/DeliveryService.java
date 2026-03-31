package com.ragini.fleetmanagement.service;

import com.ragini.fleetmanagement.entity.Delivery;
import com.ragini.fleetmanagement.entity.Vehicle;
import com.ragini.fleetmanagement.repository.DeliveryRepository;
import com.ragini.fleetmanagement.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepo;

    @Autowired
    private VehicleRepository vehicleRepo;

    public Delivery saveDelivery(Delivery delivery) {

        // OPTIONAL: validate vehicle exists
        if (delivery.getVehicle() != null) {
            Long vehicleId = delivery.getVehicle().getId();
            Vehicle vehicle = vehicleRepo.findById(vehicleId).orElse(null);
            delivery.setVehicle(vehicle);
        }

        return deliveryRepo.save(delivery);
    }

    public List<Delivery> getAllDeliveries() {
        return deliveryRepo.findAll();
    }
}