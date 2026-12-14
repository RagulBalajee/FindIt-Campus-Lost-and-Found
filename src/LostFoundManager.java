
import java.io.*;
import java.util.ArrayList;

public class LostFoundManager {

    private ArrayList<Item> items;
    private int nextId;

    private final String FILE_NAME = "items.dat";

    public LostFoundManager() {

        items = new ArrayList<>();
        nextId = 1;

        loadItems();
    }

    // Add a new lost or found item

    public void addItem(String type, String studentName,
                        String itemName, String category,
                        String color, String location,
                        String description, String contact) {

        Item item = new Item(
            nextId,
            type,
            studentName,
            itemName,
            category,
            color,
            location,
            description,
            contact
        );

        items.add(item);

        System.out.println("\nItem registered successfully!");
        System.out.println("Your Item ID is: " + nextId);

        nextId++;

        saveItems();
    }

    // Display all registered items

    public void displayAllItems() {

        if (items.isEmpty()) {
            System.out.println("\nNo items registered yet.");
            return;
        }

        System.out.println("\n========== ALL ITEM REPORTS ==========");

        for (Item item : items) {
            item.displayDetails();
        }
    }

    // Search items using a keyword

    public void searchItems(String keyword) {

        boolean found = false;

        System.out.println("\n========== SEARCH RESULTS ==========");

        for (Item item : items) {

            if (item.getItemName().toLowerCase().contains(keyword.toLowerCase())
                || item.getCategory().toLowerCase().contains(keyword.toLowerCase())
                || item.getColor().toLowerCase().contains(keyword.toLowerCase())
                || item.getLocation().toLowerCase().contains(keyword.toLowerCase())
                || item.getStudentName().toLowerCase().contains(keyword.toLowerCase())
                || item.getDescription().toLowerCase().contains(keyword.toLowerCase())) {

                item.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching items found.");
        }
    }

    // Find possible lost and found matches

    public void findMatches() {

        boolean matchFound = false;

        System.out.println("\n========== POSSIBLE MATCHES ==========");

        for (Item lost : items) {

            if (!lost.getType().equals("LOST")) {
                continue;
            }

            for (Item found : items) {

                if (!found.getType().equals("FOUND")) {
                    continue;
                }

                boolean sameName =
                    lost.getItemName().equalsIgnoreCase(found.getItemName())
                    || lost.getItemName().toLowerCase().contains(
                        found.getItemName().toLowerCase())
                    || found.getItemName().toLowerCase().contains(
                        lost.getItemName().toLowerCase());

                boolean sameCategory =
                    lost.getCategory().equalsIgnoreCase(found.getCategory());

                if (sameName && sameCategory) {

                    System.out.println("\nPossible Match Found!");

                    System.out.println("\nLOST ITEM:");
                    lost.displayDetails();

                    System.out.println("\nFOUND ITEM:");
                    found.displayDetails();

                    matchFound = true;
                }
            }
        }

        if (!matchFound) {
            System.out.println("No possible matches found.");
        }
    }

    // Delete a resolved item using its ID

    public void deleteItem(int id) {

        boolean removed = false;

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).getId() == id) {

                items.remove(i);
                removed = true;
                break;
            }
        }

        if (removed) {

            System.out.println("\nItem deleted successfully!");

            saveItems();

        } else {

            System.out.println("\nInvalid Item ID.");
        }
    }

    // Save all items to a local file

    private void saveItems() {

        try {

            ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream(FILE_NAME)
                );

            output.writeObject(items);
            output.close();

        } catch (IOException e) {

            System.out.println("Error saving item data: " + e.getMessage());
        }
    }

    // Load saved items when application starts

    @SuppressWarnings("unchecked")
    private void loadItems() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try {

            ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream(FILE_NAME)
                );

            items = (ArrayList<Item>) input.readObject();

            input.close();

            for (Item item : items) {

                if (item.getId() >= nextId) {
                    nextId = item.getId() + 1;
                }
            }

            System.out.println("Previous records loaded successfully!");

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Could not load saved records: " + e.getMessage());
        }
    }
}
