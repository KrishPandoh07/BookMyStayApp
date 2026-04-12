package usecase9;

import usecase3.RoomInventory;
import usecase5.Reservation;

/**
 * Validates booking requests
 */
public class ReservationValidator {

    /**
     * Validate reservation
     */
    public void validate(Reservation reservation, RoomInventory inventory)
            throws InvalidBookingException {

        if (reservation == null) {
            throw new InvalidBookingException("Reservation cannot be null");
        }

        if (reservation.getGuestName() == null ||
                reservation.getGuestName().isEmpty()) {
            throw new InvalidBookingException("Guest name is required");
        }

        String roomType = reservation.getRoomType();

        if (roomType == null || roomType.isEmpty()) {
            throw new InvalidBookingException("Room type is required");
        }

        int available = inventory.getAvailability(roomType);

        if (available < 0) {
            throw new InvalidBookingException("Invalid inventory state");
        }

        if (available == 0) {
            throw new InvalidBookingException(
                    "No rooms available for type: " + roomType);
        }
    }
}