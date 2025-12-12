package com.example.parkinglot.model;

public class Bus implements Vehicle {
    private final String licensePlate;

    public Bus(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    @Override
    public String getLicensePlate() {
        return licensePlate;
    }
}
