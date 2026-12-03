package parkinglot;

class ParkingSpot {
    int spotId;
    String type;
    boolean occupied;
    Vehicle vehicle;

    ParkingSpot(int spotId, String type) {
        this.spotId = spotId;
        this.type = type;
        this.occupied = false;
    }

    boolean canFit(Vehicle vehicle) {
        if (vehicle.getType().equals("Bike"))
            return true;

        if (vehicle.getType().equals("Car"))
            return type.equals("Compact") || type.equals("Large");

        if (vehicle.getType().equals("Truck"))
            return type.equals("Large");

        return false;
    }

    void park(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.occupied = true;
    }

    void removeVehicle() {
        this.vehicle = null;
        this.occupied = false;
    }
}
