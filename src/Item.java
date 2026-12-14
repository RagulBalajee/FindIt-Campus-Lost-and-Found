
import java.io.Serializable;

public class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String type;
    private String studentName;
    private String itemName;
    private String category;
    private String color;
    private String location;
    private String description;
    private String contact;

    public Item(int id, String type, String studentName,
                String itemName, String category, String color,
                String location, String description, String contact) {

        this.id = id;
        this.type = type;
        this.studentName = studentName;
        this.itemName = itemName;
        this.category = category;
        this.color = color;
        this.location = location;
        this.description = description;
        this.contact = contact;
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public String getColor() {
        return color;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public String getContact() {
        return contact;
    }

    public void displayDetails() {

        System.out.println("----------------------------------");
        System.out.println("Item ID       : " + id);
        System.out.println("Report Type   : " + type);
        System.out.println("Student Name  : " + studentName);
        System.out.println("Item Name     : " + itemName);
        System.out.println("Category      : " + category);
        System.out.println("Colour        : " + color);
        System.out.println("Location      : " + location);
        System.out.println("Description   : " + description);
        System.out.println("Contact       : " + contact);
        System.out.println("----------------------------------");
    }
}

