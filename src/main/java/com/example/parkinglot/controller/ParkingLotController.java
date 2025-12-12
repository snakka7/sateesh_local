package com.example.parkinglot.controller;

import com.example.parkinglot.model.ParkingSpot;
import com.example.parkinglot.model.Vehicle;
import com.example.parkinglot.service.ParkingLotService;
import com.example.parkinglot.factory.FactoryProducer;
import com.example.parkinglot.factory.VehicleFactory;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/parking")
public class ParkingLotController {

    private final ParkingLotService service;

    public ParkingLotController(ParkingLotService service) {
        this.service = service;
    }

    @PostMapping("/park")
    public String parkVehicle(@RequestParam String type, @RequestParam String licensePlate) {
        VehicleFactory factory;
        try {
            factory = FactoryProducer.getFactory(type);
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }

        Vehicle v = factory.createVehicle(licensePlate);
        boolean success = service.parkVehicle(v);
        return success ? "Vehicle parked successfully!" : "No available spot for this vehicle!";
    }

    @PostMapping("/unpark")
    public String unparkVehicle(@RequestParam String licensePlate) {
        boolean success = service.unparkVehicle(licensePlate);
        return success ? "Vehicle unparked successfully!" : "Vehicle not found!";
    }

    @GetMapping("/status")
    public List<ParkingSpot> getStatus() {
        return service.getAllSpots();
    }
}
