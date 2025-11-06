package com.uber.matchingservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/match")
public class DriverMatchController {

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/driver")
    public ResponseEntity<List<NearbyDriver>> matchDrivers(@RequestBody RiderLocation rider) {
        String locationServiceUrl = "http://localhost:8081/location/all"; // mock endpoint
        Map<String, LocationDTO> driverLocations = restTemplate.getForObject(locationServiceUrl, Map.class);

        List<NearbyDriver> nearby = new ArrayList<>();
        for (Map.Entry<String, LocationDTO> entry : driverLocations.entrySet()) {
            LocationDTO loc = entry.getValue();
            double distance = HaversineUtil.distance(
                    rider.getLatitude(), rider.getLongitude(),
                   loc.getLatitude(),
                   loc.getLongitude()
            );
            if (distance <= 5.0) {
                nearby.add(new NearbyDriver(entry.getKey(), distance));
            }
        }

        List<NearbyDriver> sorted = nearby.stream()
                .sorted(Comparator.comparingDouble(NearbyDriver::getDistance))
                .collect(Collectors.toList());
        //nearby.sort(Comparator.comparingDouble(NearbyDriver::getDistance));
        return ResponseEntity.ok(sorted);
    }
}
