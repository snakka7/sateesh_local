package com.example.parkinglot.factory;

import com.example.parkinglot.model.Bus;
import com.example.parkinglot.model.Vehicle;

public class BusFactory implements VehicleFactory {
    @Override
    public Vehicle createVehicle(String licensePlate) {
        return new Bus(licensePlate);
    }
}
