
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       FINDIT APPLICATION");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter lost item name: ");
        String itemName = sc.nextLine();

        System.out.print("Enter item colour: ");
        String colour = sc.nextLine();

        System.out.print("Where did you lose it? ");
        String location = sc.nextLine();

        System.out.println("\n========== ITEM DETAILS ==========");

        System.out.println("Student Name: " + studentName);
        System.out.println("Item Name: " + itemName);
        System.out.println("Colour: " + colour);
        System.out.println("Lost Location: " + location);

        System.out.println("==================================");

        sc.close();
    }
}
