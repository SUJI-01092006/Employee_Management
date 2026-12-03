package parkinglot;

import java.time.LocalDateTime;

class ParkingTicket {
    String ticketId;
    Vehicle vehicle;
    ParkingSpot spot;
    LocalDateTime entryTime;

    ParkingTicket(String ticketId, Vehicle vehicle,
                  ParkingSpot spot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
    }
}
