package com.example.parkinglot.service;

import com.example.parkinglot.model.*;
import com.example.parkinglot.strategy.*;
import com.example.parkinglot.observer.*;

import java.util.*;

public class ParkingLotService {

    private static ParkingLotService instance; // singleton instance

    private final List<ParkingSpot> spots = new ArrayList<>();
    private final List<ParkingLotObserver> observers = new ArrayList<>();
    private final ParkingStrategy strategy = new FirstAvailableStrategy();

    // private constructor to prevent instantiation
    private ParkingLotService() {
        // create 5 parking spots
        for (int i = 1; i <= 5; i++) {
            spots.add(new ParkingSpot(i));
        }

        // add a manager observer
        observers.add(new ParkingLotManager());
    }

    // synchronized method to get singleton instance
    public static synchronized ParkingLotService getInstance() {
        if (instance == null) {
        	synchronized (ParkingLotService.class) {
        		if (instance == null) {
        			instance = new ParkingLotService();
        		}
			}
        }
        return instance;
    }

    private void notifyObservers(ParkingSpot spot) {
        for (ParkingLotObserver o : observers) o.update(spot);
    }

    public boolean parkVehicle(Vehicle v) {
        ParkingSpot spot = strategy.findSpot(spots, v);
        if (spot != null) {
            spot.park(v);
            notifyObservers(spot);
            return true;
        }
        return false;
    }

    public boolean unparkVehicle(String licensePlate) {
        for (ParkingSpot spot : spots) {
            if (spot.isOccupied() && spot.getCurrentVehicle().getLicensePlate().equals(licensePlate)) {
                spot.leave();
                notifyObservers(spot);
                return true;
            }
        }
        return false;
    }

    public List<ParkingSpot> getAllSpots() {
        return spots;
    }
}
