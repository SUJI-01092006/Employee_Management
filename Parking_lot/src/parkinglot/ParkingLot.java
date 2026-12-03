package parkinglot;

import java.util.*;

class ParkingLot {

    String name;
    ArrayList<ParkingFloor> floors = new ArrayList<>();

    HashMap<String, ParkingTicket> tickets = new HashMap<>();

    FeeCalculator calculator = new FeeCalculator();
    Payment payment = new Payment();

    ParkingLot(String name) {
        this.name = name;

        floors.add(new ParkingFloor(1));
        floors.add(new ParkingFloor(2));
    }

    void parkVehicle(Vehicle vehicle) {

        if (tickets.containsKey(vehicle.getNumber())) {
            System.out.println("Vehicle already parked!");
            return;
        }

        for (ParkingFloor floor : floors) {

            for (ParkingSpot spot : floor.spots) {

                if (!spot.occupied && spot.canFit(vehicle)) {

                    spot.park(vehicle);

                    String ticketId = UUID.randomUUID().toString();

                    ParkingTicket ticket = new ParkingTicket(
                        ticketId, vehicle, spot
                    );

                    tickets.put(vehicle.getNumber(), ticket);

                    System.out.println("\nVehicle Parked Successfully!");
                    System.out.println("Vehicle: " + vehicle.getNumber());
                    System.out.println("Ticket ID: " + ticketId);
                    System.out.println("Floor: " + floor.floorNumber);
                    System.out.println("Spot: " + spot.spotId);

                    return;
                }
            }
        }

        System.out.println("No Suitable Parking Spot Available!");
    }

    void unparkVehicle(String vehicleNumber) {

        ParkingTicket ticket = tickets.get(vehicleNumber);

        if (ticket == null) {
            System.out.println("Vehicle Not Found!");
            return;
        }

        double fee = calculator.calculateFee(ticket);

        System.out.println("\nVehicle Exit Details");
        System.out.println("Vehicle: " + vehicleNumber);
        System.out.println("Ticket: " + ticket.ticketId);

        if (payment.makePayment(fee)) {

            ticket.spot.removeVehicle();
            tickets.remove(vehicleNumber);

            System.out.println("Vehicle Unparked Successfully!");
            System.out.println("Parking Spot Released!");
        }
    }

    void displayStatus() {

        System.out.println("\nParking Lot Status");

        for (ParkingFloor floor : floors) {

            System.out.println("\nFloor: " + floor.floorNumber);

            for (ParkingSpot spot : floor.spots) {

                System.out.println(
                    "Spot " + spot.spotId + " : " +
                    (spot.occupied ? "Occupied" : "Available")
                );
            }
        }
    }
}
