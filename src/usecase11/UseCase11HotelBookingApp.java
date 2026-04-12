package usecase11;

import usecase3.RoomInventory;
import usecase5.Reservation;

import java.util.LinkedList;
import java.util.Queue;

public class UseCase11HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        Queue<Reservation> queue = new LinkedList<>();

        // Multiple requests (same room type → conflict)
        queue.add(new Reservation("Krishna", "Single"));
        queue.add(new Reservation("Rahul", "Single"));
        queue.add(new Reservation("Aman", "Single"));
        queue.add(new Reservation("Rohit", "Single"));

        ConcurrentBookingProcessor processor =
                new ConcurrentBookingProcessor(queue, inventory);

        // Create multiple threads
        Thread t1 = new Thread(processor::processBookings, "Thread-1");
        Thread t2 = new Thread(processor::processBookings, "Thread-2");
        Thread t3 = new Thread(processor::processBookings, "Thread-3");

        // Start threads
        t1.start();
        t2.start();
        t3.start();
    }
}