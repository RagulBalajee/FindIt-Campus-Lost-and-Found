
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LostFoundManager manager = new LostFoundManager();

        int choice;

        System.out.println("====================================");
        System.out.println("       FINDIT - CAMPUS SYSTEM");
        System.out.println("====================================");

        do {

            System.out.println("\n========== MAIN MENU ==========");

            System.out.println("1. Report Lost Item");
            System.out.println("2. Report Found Item");
            System.out.println("3. View All Items");
            System.out.println("4. Search Items");
            System.out.println("5. Find Possible Matches");
            System.out.println("6. Delete Resolved Item");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");

            while (!sc.hasNextInt()) {

                System.out.println("Please enter a valid number.");
                sc.nextLine();

                System.out.print("Enter your choice: ");
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    reportItem(sc, manager, "LOST");
                    break;

                case 2:
                    reportItem(sc, manager, "FOUND");
                    break;

                case 3:
                    manager.displayAllItems();
                    break;

                case 4:

                    System.out.print("Enter search keyword: ");

                    String keyword = sc.nextLine();

                    manager.searchItems(keyword);
                    break;

                case 5:
                    manager.findMatches();
                    break;

                case 6:

                    System.out.print("Enter Item ID to delete: ");

                    while (!sc.hasNextInt()) {
                        System.out.println("Please enter a valid ID.");
                        sc.nextLine();
                        System.out.print("Enter Item ID to delete: ");
                    }

                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Confirm deletion? (yes/no): ");

                    String confirmation = sc.nextLine();

                    if (confirmation.equalsIgnoreCase("yes")) {

                        manager.deleteItem(id);

                    } else {

                        System.out.println("Deletion cancelled.");
                    }

                    break;

                case 7:

                    System.out.println("\nThank you for using FindIt!");
                    System.out.println("Goodbye!");

                    break;

                default:

                    System.out.println("\nInvalid choice. Try again.");
            }

        } while (choice != 7);

        sc.close();
    }

    // Collect item details from the user

    public static void reportItem(
        Scanner sc,
        LostFoundManager manager,
        String type
    ) {

        System.out.println("\n========== " + type + " ITEM ==========");

        System.out.print("Enter your name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter item name: ");
        String itemName = sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter item colour: ");
        String color = sc.nextLine();

        System.out.print("Enter location: ");
        String location = sc.nextLine();

        System.out.print("Enter description: ");
        String description = sc.nextLine();

        System.out.print("Enter contact number: ");
        String contact = sc.nextLine();

        manager.addItem(
            type,
            studentName,
            itemName,
            category,
            color,
            location,
            description,
            contact
        );
    }
}
