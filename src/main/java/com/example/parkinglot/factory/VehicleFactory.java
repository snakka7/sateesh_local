package com.example.parkinglot.factory;

import com.example.parkinglot.model.Vehicle;

public interface VehicleFactory {
    Vehicle createVehicle(String licensePlate);
}
