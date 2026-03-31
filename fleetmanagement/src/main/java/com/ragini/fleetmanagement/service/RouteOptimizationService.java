package com.ragini.fleetmanagement.service;

import com.ragini.fleetmanagement.entity.Delivery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RouteOptimizationService {

    @Autowired
    private DistanceService distanceService;

    public List<Delivery> optimizeRoute(List<Delivery> deliveries) {

        if (deliveries == null || deliveries.isEmpty()) {
            return new ArrayList<>();
        }

        List<Delivery> optimized = new ArrayList<>();
        Set<Delivery> visited = new HashSet<>();

        Delivery current = deliveries.get(0);
        optimized.add(current);
        visited.add(current);

        while (optimized.size() < deliveries.size()) {

            Delivery nearest = null;
            double minDistance = Double.MAX_VALUE;

            for (Delivery d : deliveries) {
                if (!visited.contains(d)) {

                    double dist = distanceService.getDistance(
                            current.getLatitude(), current.getLongitude(),
                            d.getLatitude(), d.getLongitude()
                    );

                    if (dist < minDistance) {
                        minDistance = dist;
                        nearest = d;
                    }
                }
            }

            optimized.add(nearest);
            visited.add(nearest);
            current = nearest;
        }

        return optimized;
    }
}