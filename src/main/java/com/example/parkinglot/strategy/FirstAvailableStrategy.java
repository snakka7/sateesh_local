package com.example.parkinglot.strategy;

import com.example.parkinglot.model.ParkingSpot;
import com.example.parkinglot.model.Vehicle;
import java.util.List;

public class FirstAvailableStrategy implements ParkingStrategy {
    @Override
    public ParkingSpot findSpot(List<ParkingSpot> spots, Vehicle v) {
        for (ParkingSpot spot : spots) {
            if (spot.spotAvailable(v)) return spot;
        }
        return null;
    }
}
