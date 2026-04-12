package usecase5;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Manages booking requests using FIFO
 */
public class BookingRequestQueue {

    private Queue<Reservation> bookingQueue;

    public BookingRequestQueue() {
        bookingQueue = new LinkedList<>();
    }

    /**
     * Add booking request
     */
    public void addRequest(Reservation reservation) {
        bookingQueue.add(reservation);
        System.out.println("Request added: " + reservation.getGuestName() +
                " -> " + reservation.getRoomType());
    }

    /**
     * View all requests
     */
    public void displayQueue() {
        System.out.println("\n=== Booking Queue (FIFO Order) ===");

        for (Reservation r : bookingQueue) {
            System.out.println(r.getGuestName() + " requested " + r.getRoomType());
        }
    }
}