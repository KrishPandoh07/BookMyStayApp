package usecase4;

import usecase2.*;
import usecase3.RoomInventory;

public class UseCase4HotelBookingApp {

    public static void main(String[] args) {

        // Inventory (state)
        RoomInventory inventory = new RoomInventory();

        // Room objects (domain)
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Search service (read-only)
        RoomSearchService searchService = new RoomSearchService();

        // Perform search
        searchService.searchAvailableRooms(
                inventory,
                single,
                doubleRoom,
                suite
        );

        System.out.println("\nSearch completed (no changes made to inventory).");
    }
}