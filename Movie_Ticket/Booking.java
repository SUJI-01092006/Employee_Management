import java.util.List;

public class Booking {

    int bookingId;
    User user;
    Movie movie;
    Theatre theatre;
    List<Seat> seats;

    public Booking(int bookingId, User user,
                   Movie movie, Theatre theatre,
                   List<Seat> seats) {

        this.bookingId = bookingId;
        this.user = user;
        this.movie = movie;
        this.theatre = theatre;
        this.seats = seats;
    }

    public void bookTicket() {

        int totalAmount = 0;

        // Check seat availability
        for (Seat seat : seats) {

            if (seat.isBooked) {
                System.out.println(
                    seat.seatNumber + " already booked");
                return;
            }

            totalAmount += seat.price;
        }

        // Payment
        Payment payment = new Payment();

        if (payment.makePayment(totalAmount)) {

            for (Seat seat : seats) {
                seat.isBooked = true;
            }

            System.out.println("Booking Successful!");

            System.out.println("Booking ID: " + bookingId);
            System.out.println("User: " + user.name);
            System.out.println("Movie: " + movie.name);
            System.out.println("Theatre: " + theatre.name);

            System.out.println("Selected Seats:");

            for (Seat seat : seats) {
                System.out.println(seat.seatNumber);
            }

            System.out.println(
                "Total Amount: Rs." + totalAmount);
        }
    }
}
