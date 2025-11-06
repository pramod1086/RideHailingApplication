package com.uber.locationservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/location")
public class DriverLocationController {

    private final Map<String, LocationDTO> driverLocations = new ConcurrentHashMap<>();

    @PostMapping("/update")
    public ResponseEntity<String> updateLocation(@RequestBody LocationDTO location) {
        driverLocations.put(location.getDriverId(), location);
        return ResponseEntity.ok("Location updated");
    }

    @GetMapping("/{driverId}")
    public ResponseEntity<LocationDTO> getLocation(@PathVariable String driverId) {
        LocationDTO loc = driverLocations.get(driverId);
        return loc != null ? ResponseEntity.ok(loc) : ResponseEntity.notFound().build();
    }

    @GetMapping("/all")
    public Map<String, LocationDTO> getAllDriverLocations() {
        // Mock driver data
        Map<String, LocationDTO> driverLocations = new HashMap<>();
        driverLocations.put("driver-123", new LocationDTO(12.9716, 77.5946));
        driverLocations.put("driver-456", new LocationDTO(12.9611, 77.6387));
        driverLocations.put("driver-789", new LocationDTO(12.9532, 77.4905));
        return driverLocations;
    }

    @GetMapping("/nearby")
    public Map<String, LocationDTO> getNearbyDrivers(
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam(defaultValue = "5") double radius) {

        return driverLocations.entrySet().stream()
                .filter(entry -> {
                    LocationDTO loc = entry.getValue();
                    double distance = HaversineUtil.distance(lat, lon, loc.getLatitude(), loc.getLongitude());
                    return distance <= radius;
                })
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
