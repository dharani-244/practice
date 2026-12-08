import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class EmployeeSalaryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Employee> employees = new HashMap<>();

        while (true) {

            System.out.println("\n===== Employee Salary Management =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Salary");
            System.out.println("4. Remove Employee");
            System.out.println("5. Display Employees Earning Above ₹50,000");
            System.out.println("6. Display All Employees");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    employees.put(id, new Employee(name, salary));
                    System.out.println("Employee Added Successfully.");
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();

                    if (employees.containsKey(id)) {

                        Employee e = employees.get(id);

                        System.out.println("Employee ID : " + id);
                        System.out.println("Employee Name : " + e.name);
                        System.out.println("Salary : ₹" + e.salary);

                    } else {
                        System.out.println("Employee Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();

                    if (employees.containsKey(id)) {

                        System.out.print("Enter New Salary: ");
                        salary = sc.nextDouble();

                        employees.get(id).salary = salary;

                        System.out.println("Salary Updated Successfully.");

                    } else {
                        System.out.println("Employee Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();

                    if (employees.remove(id) != null) {
                        System.out.println("Employee Removed Successfully.");
                    } else {
                        System.out.println("Employee Not Found.");
                    }
                    break;

                case 5:
                    boolean found = false;

                    System.out.println("\nEmployees Earning Above ₹50,000:");

                    for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {

                        Employee e = entry.getValue();

                        if (e.salary > 50000) {

                            System.out.println(
                                    "ID: " + entry.getKey()
                                    + ", Name: " + e.name
                                    + ", Salary: ₹" + e.salary);

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Employees Found.");
                    }
                    break;

                case 6:
                    if (employees.isEmpty()) {
                        System.out.println("No Employee Records Available.");
                    } else {

                        System.out.println("\nEmployee Details:");

                        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {

                            Employee e = entry.getValue();

                            System.out.println(
                                    "ID: " + entry.getKey()
                                    + ", Name: " + e.name
                                    + ", Salary: ₹" + e.salary);
                        }
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
