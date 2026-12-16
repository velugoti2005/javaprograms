package customexceptions;
class NoSeatsAvailableException extends Exception {
    NoSeatsAvailableException(String msg) {
        super(msg);
    }
}

public class TicketBooking {
    public static void main(String[] args) {
        int availableSeats = 100;

        try {
            if (availableSeats <= 0) {
                throw new NoSeatsAvailableException(
                    "No seats available for booking!"
                );
            }

            System.out.println("Ticket booked successfully.");
        }
        catch (NoSeatsAvailableException e) {
            System.out.println(e.getMessage());
        }
    }
}

