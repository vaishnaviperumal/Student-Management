package studentmanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class Student {

    public static void main(String[] args) {
        // Starts empty so records are added through user input
        ArrayList<String> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // Display menu choices
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Update First Student");
        System.out.println("4. Delete First Student");
        System.out.print("Enter your choice (1-4): ");

        int choice = sc.nextInt();
        sc.nextLine(); // Clear extra Enter key

        switch (choice) {
            case 1:
                // Add a new student to the ArrayList
                System.out.print("Enter student details (ID - Name - Course): ");
                String newStudent = sc.nextLine();
                students.add(newStudent);
                System.out.println("Added successfully! Current list: " + students);
                break;

            case 2:
                // Retrieve data from the ArrayList
                System.out.println("Current students in list: " + students);
                break;

            case 3:
                // Update the first item if present
                if (students.isEmpty()) {
                    System.out.println("List is empty. Nothing to update.");
                } else {
                    System.out.print("Enter updated details for first student: ");
                    String updatedStudent = sc.nextLine();
                    students.set(0, updatedStudent);
                    System.out.println("Updated list: " + students);
                }
                break;

            case 4:
                // Delete the first item if present
                if (students.isEmpty()) {
                    System.out.println("List is empty. Nothing to delete.");
                } else {
                    students.remove(0);
                    System.out.println("Deleted first student! Current list: " + students);
                }
                break;

            default:
                System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
                break;
        }

        sc.close();
    }
}
