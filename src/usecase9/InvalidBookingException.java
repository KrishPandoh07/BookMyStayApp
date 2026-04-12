package usecase9;

/**
 * Custom exception for invalid bookings
 */
public class InvalidBookingException extends Exception {

    public InvalidBookingException(String message) {
        super(message);
    }
}