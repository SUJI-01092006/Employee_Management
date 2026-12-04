import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Create movie
        Movie movie = new Movie("Leo", 160);

        // Create user
        User user = new User("Suji");

        // Create theatre
        Theatre theatre = new Theatre(
            "PVR Cinemas", "Coimbatore");

        // Create seats
        Seat s1 = new Seat("A1", 150);
        Seat s2 = new Seat("A2", 150);
        Seat s3 = new Seat("A3", 150);

        // Select seats
        List<Seat> selectedSeats = new ArrayList<>();

        selectedSeats.add(s1);
        selectedSeats.add(s2);

        // Create booking
        Booking booking = new Booking(
            101, user, movie, theatre, selectedSeats);

        // Book ticket
        booking.bookTicket();
    }
}
