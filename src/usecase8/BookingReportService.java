package usecase8;

import usecase5.Reservation;
import java.util.*;

/**
 * Generates reports from booking history
 */
public class BookingReportService {

    /**
     * Display all bookings
     */
    public void displayAllBookings(BookingHistory history) {

        System.out.println("=== Booking History ===");

        for (Reservation r : history.getAllReservations()) {
            System.out.println(r.getGuestName() +
                    " booked " + r.getRoomType());
        }
    }

    /**
     * Generate summary report
     */
    public void generateSummary(BookingHistory history) {

        Map<String, Integer> countByType = new HashMap<>();

        for (Reservation r : history.getAllReservations()) {

            String type = r.getRoomType();

            countByType.put(type,
                    countByType.getOrDefault(type, 0) + 1);
        }

        System.out.println("\n=== Booking Summary ===");

        for (String type : countByType.keySet()) {
            System.out.println(type + " rooms booked: " + countByType.get(type));
        }
    }
}