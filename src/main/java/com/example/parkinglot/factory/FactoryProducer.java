package com.example.parkinglot.factory;

public class FactoryProducer {
    public static VehicleFactory getFactory(String type) {
        return switch (type.toLowerCase()) {
            case "car" -> new CarFactory();
            case "motorcycle" -> new MotorcycleFactory();
            case "bus" -> new BusFactory();
            default -> throw new IllegalArgumentException("Unknown vehicle type: " + type);
        };
    }
}
