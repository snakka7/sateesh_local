package com.example.parkinglot.observer;

import com.example.parkinglot.model.ParkingSpot;

public interface ParkingLotObserver {
    void update(ParkingSpot spot);
}
