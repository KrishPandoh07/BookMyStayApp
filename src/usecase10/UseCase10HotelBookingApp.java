package usecase10;

import usecase3.RoomInventory;

public class UseCase10HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        CancellationService service = new CancellationService();

        // Simulate confirmed bookings (from UC6)
        service.registerBooking("S101", "Single");
        service.registerBooking("D202", "Double");
        service.registerBooking("SU303", "Suite");

        // Cancel bookings
        service.cancelBooking("D202", inventory);
        service.cancelBooking("S101", inventory);

        // Invalid cancellation
        service.cancelBooking("X999", inventory);

        // Show rollback order
        service.showRollbackStack();

        System.out.println("\nCancellation process completed.");
    }
}