package com.example.parkinglot.factory;

import com.example.parkinglot.model.Car;
import com.example.parkinglot.model.Vehicle;

public class CarFactory implements VehicleFactory {
    @Override
    public Vehicle createVehicle(String licensePlate) {
        return new Car(licensePlate);
    }
}
