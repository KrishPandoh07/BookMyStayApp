package usecase3;

public class UseCase3HotelBookingApp {

    public static void main(String[] args) {

        // Initialize inventory
        RoomInventory inventory = new RoomInventory();

        // Display current inventory
        inventory.displayInventory();

        // Simulate booking (update availability)
        System.out.println("\nBooking 1 Single Room...");
        int current = inventory.getAvailability("Single");
        inventory.updateAvailability("Single", current - 1);

        // Show updated inventory
        System.out.println("\nUpdated Inventory:");
        inventory.displayInventory();
    }
}