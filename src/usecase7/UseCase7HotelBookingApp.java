package usecase7;

public class UseCase7HotelBookingApp {

    public static void main(String[] args) {

        AddOnServiceManager manager = new AddOnServiceManager();

        // Assume reservation IDs from UC6
        String res1 = "S101";
        String res2 = "D202";

        // Create services
        AddOnService breakfast = new AddOnService("Breakfast", 500);
        AddOnService spa = new AddOnService("Spa", 1500);
        AddOnService pickup = new AddOnService("Airport Pickup", 800);

        // Add services
        manager.addService(res1, breakfast);
        manager.addService(res1, spa);
        manager.addService(res2, pickup);

        // Display
        manager.displayServices(res1);
        manager.displayServices(res2);

        // Cost calculation
        System.out.println("\nTotal cost for " + res1 + ": Rs." +
                manager.calculateTotalCost(res1));

        System.out.println("Total cost for " + res2 + ": Rs." +
                manager.calculateTotalCost(res2));
    }
}