package usecase8;

import usecase5.Reservation;
import java.util.*;

/**
 * CLASS - BookingHistory
 *
 * Stores confirmed reservations
 */
public class BookingHistory {

    private List<Reservation> confirmedReservations;

    public BookingHistory() {
        confirmedReservations = new ArrayList<>();
    }

    /**
     * Add confirmed reservation
     */
    public void addReservation(Reservation reservation) {
        confirmedReservations.add(reservation);
    }

    /**
     * Get all reservations
     */
    public List<Reservation> getAllReservations() {
        return confirmedReservations;
    }
}