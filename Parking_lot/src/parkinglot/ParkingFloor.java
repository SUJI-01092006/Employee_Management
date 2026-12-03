package parkinglot;

import java.util.*;

class ParkingFloor {
    int floorNumber;
    ArrayList<ParkingSpot> spots = new ArrayList<>();

    ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;

        for (int i = 1; i <= 5; i++) {
            spots.add(new ParkingSpot(i, "Motorcycle"));
        }

        for (int i = 6; i <= 10; i++) {
            spots.add(new ParkingSpot(i, "Compact"));
        }

        for (int i = 11; i <= 15; i++) {
            spots.add(new ParkingSpot(i, "Large"));
        }
    }
}
