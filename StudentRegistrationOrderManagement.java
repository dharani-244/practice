import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentRegistrationOrderManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();

        while (true) {
            System.out.println("\n===== Student Registration System =====");
            System.out.println("1. Add Registration");
            System.out.println("2. Remove Registration");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Display Students in Registration Order");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    students.put(id, name);
                    System.out.println("Registration Added Successfully.");
                    break;

                case 2:
                    System.out.print("Enter Student ID to Remove: ");
                    id = sc.nextInt();

                    if (students.containsKey(id)) {
                        students.remove(id);
                        System.out.println("Registration Cancelled Successfully.");
                    } else {
                        System.out.println("Student ID Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to Search: ");
                    id = sc.nextInt();

                    if (students.containsKey(id)) {
                        System.out.println("Student Name: " + students.get(id));
                    } else {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No Registrations Available.");
                    } else {
                        System.out.println("\nStudents in Registration Order:");

                        for (Map.Entry<Integer, String> entry : students.entrySet()) {
                            System.out.println(
                                    "ID: " + entry.getKey() +
                                    ", Name: " + entry.getValue());
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
