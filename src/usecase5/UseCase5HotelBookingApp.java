package usecase5;

public class UseCase5HotelBookingApp {

    public static void main(String[] args) {

        BookingRequestQueue queue = new BookingRequestQueue();

        // Simulate booking requests
        queue.addRequest(new Reservation("Krishna", "Single"));
        queue.addRequest(new Reservation("Rahul", "Double"));
        queue.addRequest(new Reservation("Ankit", "Suite"));

        // Display queue (FIFO)
        queue.displayQueue();

        System.out.println("\nRequests are stored in arrival order (FIFO).");
    }
}