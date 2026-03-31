package com.ragini.fleetmanagement.service;

import com.ragini.fleetmanagement.dto.OSRMResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class DistanceService {

    @Autowired
    private RestTemplate restTemplate;

    public double getDistance(double lat1, double lon1, double lat2, double lon2) {

        String url = "http://router.project-osrm.org/route/v1/driving/"
                + lon1 + "," + lat1 + ";" + lon2 + "," + lat2
                + "?overview=false";

        OSRMResponse response = restTemplate.getForObject(url, OSRMResponse.class);

        if (response != null && response.getRoutes() != null && !response.getRoutes().isEmpty()) {
            return response.getRoutes().get(0).getDistance(); // meters
        }

        return Double.MAX_VALUE; // fallback
    }
}