package usecase6;

import usecase3.RoomInventory;
import usecase5.Reservation;

import java.util.*;

/**
 * Handles room allocation and confirmation
 */
public class RoomAllocationService {

    // Prevent duplicate room IDs
    private Set<String> allocatedRoomIds;

    // Track assigned rooms per type
    private Map<String, Set<String>> assignedRoomsByType;

    public RoomAllocationService() {
        allocatedRoomIds = new HashSet<>();
        assignedRoomsByType = new HashMap<>();
    }

    /**
     * Process booking queue (FIFO)
     */
    public void processBookings(
            Queue<Reservation> queue,
            RoomInventory inventory) {

        System.out.println("=== Processing Bookings ===");

        while (!queue.isEmpty()) {

            Reservation request = queue.poll(); // FIFO

            String roomType = request.getRoomType();
            String guest = request.getGuestName();

            int available = inventory.getAvailability(roomType);

            if (available > 0) {

                // Generate unique room ID
                String roomId = generateRoomId(roomType);

                // Store in global set
                allocatedRoomIds.add(roomId);

                // Store per type
                assignedRoomsByType
                        .computeIfAbsent(roomType, k -> new HashSet<>())
                        .add(roomId);

                // Update inventory
                inventory.updateAvailability(roomType, available - 1);

                System.out.println("CONFIRMED: " + guest +
                        " → " + roomType +
                        " | Room ID: " + roomId);

            } else {
                System.out.println("FAILED: " + guest +
                        " → No " + roomType + " rooms available");
            }
        }
    }

    /**
     * Generate unique room ID
     */
    private String generateRoomId(String roomType) {

        String id;
        do {
            id = roomType.substring(0, 1).toUpperCase() +
                    (100 + new Random().nextInt(900));
        } while (allocatedRoomIds.contains(id));

        return id;
    }
}