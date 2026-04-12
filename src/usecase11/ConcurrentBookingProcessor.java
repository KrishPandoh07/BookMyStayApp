package usecase11;

import usecase3.RoomInventory;
import usecase5.Reservation;

import java.util.Queue;

/**
 * Handles concurrent booking using threads
 */
public class ConcurrentBookingProcessor {

    private Queue<Reservation> queue;
    private RoomInventory inventory;

    public ConcurrentBookingProcessor(Queue<Reservation> queue,
                                      RoomInventory inventory) {
        this.queue = queue;
        this.inventory = inventory;
    }

    /**
     * Thread-safe booking processing
     */
    public void processBookings() {

        while (true) {

            Reservation request;

            // 🔒 Critical section (queue access)
            synchronized (queue) {
                if (queue.isEmpty()) break;
                request = queue.poll();
            }

            handleBooking(request);
        }
    }

    /**
     * Thread-safe allocation
     */
    private void handleBooking(Reservation request) {

        synchronized (inventory) {

            String roomType = request.getRoomType();
            int available = inventory.getAvailability(roomType);

            if (available > 0) {

                inventory.updateAvailability(roomType, available - 1);

                System.out.println(Thread.currentThread().getName() +
                        " CONFIRMED: " +
                        request.getGuestName() + " -> " + roomType);

            } else {
                System.out.println(Thread.currentThread().getName() +
                        " FAILED: No " + roomType + " rooms for " +
                        request.getGuestName());
            }
        }
    }
}