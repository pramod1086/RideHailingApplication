package com.uber.userservice;

import lombok.Data;

@Data
public class User {
    private String id;
    private String name;
    private String phone;
    private String type; // "rider" or "driver"

    // Constructors, Getters, Setters
}
