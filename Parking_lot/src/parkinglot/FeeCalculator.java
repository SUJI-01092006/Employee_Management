package parkinglot;

import java.time.Duration;
import java.time.LocalDateTime;

class FeeCalculator {

    double calculateFee(ParkingTicket ticket) {

        long minutes = Duration.between(
            ticket.entryTime,
            LocalDateTime.now()
        ).toMinutes();

        long hours = Math.max(1, (minutes + 59) / 60);

        double rate = switch (ticket.vehicle.getType()) {
            case "Bike" -> 10;
            case "Car" -> 20;
            case "Truck" -> 30;
            default -> 0;
        };

        return hours * rate;
    }
}
