package usecase12;

import usecase3.RoomInventory;

public class UseCase12HotelBookingApp {

    public static void main(String[] args) {

        String filePath = "inventory.txt";

        RoomInventory inventory = new RoomInventory();
        FilePersistenceService persistence = new FilePersistenceService();

        // Load previous state
        persistence.loadInventory(inventory, filePath);

        // Show current state
        System.out.println("\n=== Current Inventory ===");
        inventory.displayInventory();

        // Simulate change
        inventory.updateAvailability("Single",
                inventory.getAvailability("Single") - 1);

        System.out.println("\nAfter booking one Single room:");
        inventory.displayInventory();

        // Save state
        persistence.saveInventory(inventory, filePath);

        System.out.println("\nSystem shutdown complete.");
    }
}