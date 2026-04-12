package usecase4;

import usecase2.Room;
import usecase3.RoomInventory;

/**
 * CLASS - RoomSearchService
 *
 * Use Case 4: Room Search & Availability Check
 *
 * Provides read-only access to available rooms.
 *
 * @version 4.0
 */
public class RoomSearchService {

    /**
     * Displays available rooms with details
     */
    public void searchAvailableRooms(
            RoomInventory inventory,
            Room singleRoom,
            Room doubleRoom,
            Room suiteRoom) {

        System.out.println("=== Available Rooms ===");

        // Single Room
        if (inventory.getAvailability("Single") > 0) {
            System.out.println("\n--- Single Room ---");
            singleRoom.displayRoomDetails();
            System.out.println("Available: " + inventory.getAvailability("Single"));
        }

        // Double Room
        if (inventory.getAvailability("Double") > 0) {
            System.out.println("\n--- Double Room ---");
            doubleRoom.displayRoomDetails();
            System.out.println("Available: " + inventory.getAvailability("Double"));
        }

        // Suite Room
        if (inventory.getAvailability("Suite") > 0) {
            System.out.println("\n--- Suite Room ---");
            suiteRoom.displayRoomDetails();
            System.out.println("Available: " + inventory.getAvailability("Suite"));
        }
    }
}