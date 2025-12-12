package com.example.parkinglot.observer;

import com.example.parkinglot.model.ParkingSpot;

public class ParkingLotManager implements ParkingLotObserver {
    @Override
    public void update(ParkingSpot spot) {
        System.out.println("Update: " + spot);
    }
}
