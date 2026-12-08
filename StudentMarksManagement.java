import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentMarksManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> students = new HashMap<>();

        while (true) {
            System.out.println("\n===== Student Marks Management =====");
            System.out.println("1. Add Student Marks");
            System.out.println("2. Update Marks");
            System.out.println("3. Search Marks");
            System.out.println("4. Find Highest Marks");
            System.out.println("5. Calculate Average Marks");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Display All Students");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    students.put(name, marks);
                    System.out.println("Student Added Successfully.");
                    break;

                case 2:
                    System.out.print("Enter Student Name: ");
                    name = sc.nextLine();

                    if (students.containsKey(name)) {
                        System.out.print("Enter New Marks: ");
                        marks = sc.nextInt();

                        students.put(name, marks);
                        System.out.println("Marks Updated Successfully.");
                    } else {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student Name: ");
                    name = sc.nextLine();

                    if (students.containsKey(name)) {
                        System.out.println("Marks = " + students.get(name));
                    } else {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No Student Records Available.");
                    } else {
                        String topper = "";
                        int highest = Integer.MIN_VALUE;

                        for (Map.Entry<String, Integer> entry : students.entrySet()) {
                            if (entry.getValue() > highest) {
                                highest = entry.getValue();
                                topper = entry.getKey();
                            }
                        }

                        System.out.println("Topper: " + topper);
                        System.out.println("Highest Marks: " + highest);
                    }
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No Student Records Available.");
                    } else {
                        int sum = 0;

                        for (int m : students.values()) {
                            sum += m;
                        }

                        double average = (double) sum / students.size();
                        System.out.println("Average Marks = " + average);
                    }
                    break;

                case 6:
                    System.out.println("Passed Students (Marks >= 40)");

                    boolean found = false;

                    for (Map.Entry<String, Integer> entry : students.entrySet()) {
                        if (entry.getValue() >= 40) {
                            System.out.println(entry.getKey() +
                                    " : " + entry.getValue());
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Students Passed.");
                    }
                    break;

                case 7:
                    if (students.isEmpty()) {
                        System.out.println("No Student Records Available.");
                    } else {
                        System.out.println("Student Records:");

                        for (Map.Entry<String, Integer> entry : students.entrySet()) {
                            System.out.println(entry.getKey() +
                                    " : " + entry.getValue());
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
