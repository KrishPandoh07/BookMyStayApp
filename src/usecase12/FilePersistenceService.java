package usecase12;

import usecase3.RoomInventory;

import java.io.*;
import java.util.Map;

/**
 * Handles saving and loading inventory
 */
public class FilePersistenceService {

    /**
     * Save inventory to file
     */
    public void saveInventory(RoomInventory inventory, String filePath) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            for (Map.Entry<String, Integer> entry :
                    inventory.getAllAvailability().entrySet()) {

                writer.write(entry.getKey() + "=" + entry.getValue());
                writer.newLine();
            }

            System.out.println("Inventory saved to file.");

        } catch (IOException e) {
            System.out.println("ERROR saving inventory: " + e.getMessage());
        }
    }

    /**
     * Load inventory from file
     */
    public void loadInventory(RoomInventory inventory, String filePath) {

        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("No previous data found. Starting fresh.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("=");

                if (parts.length == 2) {
                    String roomType = parts[0];
                    int count = Integer.parseInt(parts[1]);

                    inventory.updateAvailability(roomType, count);
                }
            }

            System.out.println("Inventory loaded from file.");

        } catch (IOException | NumberFormatException e) {
            System.out.println("ERROR loading inventory: " + e.getMessage());
        }
    }
}