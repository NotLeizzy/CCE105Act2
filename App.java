package CCE105Act1;

import java.util.Scanner;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner lei = new Scanner(System.in);

        System.out.println("SCHOOL CLUB MEMBER RECORD SYSTEM");
        System.out.println("Laboratory Activity 2: User-Selection Program");

        System.out.println("Enter Array Capacity:");
        int capacity = lei.nextInt();

        ArrayInterface array = new Array(capacity);

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Register member");
            System.out.println("2. Delete member");
            System.out.println("3. Search member");
            System.out.println("4. Update member");
            System.out.println("5. Display member");
            System.out.println("6. Check if array is full");
            System.out.println("7. Check if array is empty");
            System.out.println("8. Get member count");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = lei.nextInt();
            lei.nextLine(); // Consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter name to insert: ");
                    String nameToInsert = lei.nextLine();

                    if (array.insert(nameToInsert)) {
                        System.out.println("Name inserted successfully.");
                    } else {
                        System.out.println("Array is full. Cannot insert name.");
                    }
                    break;

                case 2:
                    System.out.print("Enter name to delete: ");
                    String nameToDelete = lei.nextLine();

                    if (array.delete(nameToDelete)) {
                        System.out.println("Name deleted successfully.");
                    } else {
                        System.out.println("Name not found in the array.");
                    }
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String nameToSearch = lei.nextLine();

                    if (array.search(nameToSearch)) {
                        System.out.println("Name found in the array.");
                    } else {
                        System.out.println("Name not found in the array.");
                    }
                    break;

                case 4:
                    System.out.print("Enter old name to update: ");
                    String oldName = lei.nextLine();

                    System.out.print("Enter new name: ");
                    String newName = lei.nextLine();

                    if (array.update(oldName, newName)) {
                        System.out.println("Name updated successfully.");
                    } else {
                        System.out.println("Old name not found in the array.");
                    }
                    break;

                case 5:
                    array.display();
                    break;

                case 6:
                    if (array.isFull()) {
                        System.out.println("Array is full.");
                    } else {
                        System.out.println("Array is not full.");
                    }
                    break;

                case 7:
                    if (array.isEmpty()) {
                        System.out.println("Array is empty.");
                    } else {
                        System.out.println("Array is not empty.");
                    }
                    break;

                case 8:
                    System.out.println("Member count: " + array.getCount());
                    break;

                case 9:
                    System.out.println("Exiting the program. Goodbye!");
                    lei.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}