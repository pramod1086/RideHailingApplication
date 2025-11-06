// RiderLocation.java
package com.uber.matchingservice;

// NearbyDriver.java

import lombok.Data;

@Data
public class NearbyDriver {
    private String driverId;
    private double distance;

    public NearbyDriver(String driverId, double distance) {
        this.driverId = driverId;
        this.distance = distance;
    }

    // Getters and Setters
}
