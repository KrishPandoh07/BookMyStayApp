package usecase9;

import usecase3.RoomInventory;
import usecase5.Reservation;

public class UseCase9HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        ReservationValidator validator = new ReservationValidator();

        // Test cases
        Reservation r1 = new Reservation("Krishna", "Single");
        Reservation r2 = new Reservation("", "Double"); // invalid name
        Reservation r3 = new Reservation("Rahul", "Suite");

        process(r1, validator, inventory);
        process(r2, validator, inventory);
        process(r3, validator, inventory);
    }

    private static void process(Reservation r,
                                ReservationValidator validator,
                                RoomInventory inventory) {

        try {
            validator.validate(r, inventory);
            System.out.println("VALID booking: " +
                    r.getGuestName() + " -> " + r.getRoomType());

        } catch (InvalidBookingException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}