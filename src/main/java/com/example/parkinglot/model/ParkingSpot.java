package com.example.parkinglot.model;

public class ParkingSpot {
    private final int spotNumber;
    private boolean occupied = false;
    private Vehicle currentVehicle;

    public ParkingSpot(int spotNumber) {
        this.spotNumber = spotNumber;
    }

    public int getSpotNumber() { return spotNumber; }
    public boolean isOccupied() { return occupied; }
    public Vehicle getCurrentVehicle() { return currentVehicle; }

    public boolean spotAvailable(Vehicle v) {
        return !occupied; // now any vehicle can park in any free spot
    }

    public void park(Vehicle v) {
        this.currentVehicle = v;
        this.occupied = true;
    }

    public void leave() {
        this.currentVehicle = null;
        this.occupied = false;
    }

    @Override
    public String toString() {
        return "Spot " + spotNumber + " [" + (occupied ? "Occupied by " + currentVehicle.getLicensePlate() : "Free") + "]";
    }
}
