package usecase3;

import java.util.HashMap;
import java.util.Map;

/**
 * CLASS - RoomInventory
 *
 * Use Case 3: Centralized Room Inventory Management
 *
 * This class acts as the single source of truth
 * for room availability.
 *
 * @version 3.0
 */
public class RoomInventory {

    // Key: Room Type | Value: Available Count
    private Map<String, Integer> roomAvailability;

    /**
     * Constructor initializes inventory
     */
    public RoomInventory() {
        roomAvailability = new HashMap<>();

        // Default availability
        roomAvailability.put("Single", 5);
        roomAvailability.put("Double", 3);
        roomAvailability.put("Suite", 2);
    }

    /**
     * Get availability of a room type
     */
    public int getAvailability(String roomType) {
        return roomAvailability.getOrDefault(roomType, 0);
    }

    /**
     * Update availability
     */
    public void updateAvailability(String roomType, int count) {
        roomAvailability.put(roomType, count);
    }

    public Map<String, Integer> getAllAvailability() {
    return roomAvailability;
}

    /**
     * Display full inventory
     */
    public void displayInventory() {
        System.out.println("=== Room Inventory ===");

        for (String type : roomAvailability.keySet()) {
            System.out.println(type + " Rooms Available: " + roomAvailability.get(type));
        }
    }
}