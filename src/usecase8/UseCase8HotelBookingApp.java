package usecase8;

import usecase5.Reservation;

public class UseCase8HotelBookingApp {

    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();

        // Simulate confirmed bookings
        history.addReservation(new Reservation("Krishna", "Single"));
        history.addReservation(new Reservation("Rahul", "Double"));
        history.addReservation(new Reservation("Ankit", "Single"));
        history.addReservation(new Reservation("Rohit", "Suite"));

        // Reporting
        BookingReportService reportService = new BookingReportService();

        reportService.displayAllBookings(history);
        reportService.generateSummary(history);

        System.out.println("\nReports generated successfully.");
    }
}