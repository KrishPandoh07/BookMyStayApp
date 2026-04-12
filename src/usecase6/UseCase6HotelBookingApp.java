package usecase6;

import usecase3.RoomInventory;
import usecase5.*;

import java.util.Queue;
import java.util.LinkedList;

public class UseCase6HotelBookingApp {

    public static void main(String[] args) {

        // Inventory
        RoomInventory inventory = new RoomInventory();

        // Queue (FIFO)
        Queue<Reservation> queue = new LinkedList<>();

        // Add booking requests
        queue.add(new Reservation("Krishna", "Single"));
        queue.add(new Reservation("Rahul", "Single"));
        queue.add(new Reservation("Ankit", "Suite"));
        queue.add(new Reservation("Rohit", "Suite"));
        queue.add(new Reservation("Aman", "Suite")); // may fail

        // Allocation service
        RoomAllocationService allocator = new RoomAllocationService();

        // Process bookings
        allocator.processBookings(queue, inventory);

        System.out.println("\nAll requests processed.");
    }
}