package com.example.parkinglot.factory;

import com.example.parkinglot.model.Motorcycle;
import com.example.parkinglot.model.Vehicle;

public class MotorcycleFactory implements VehicleFactory {
    @Override
    public Vehicle createVehicle(String licensePlate) {
        return new Motorcycle(licensePlate);
    }
}
