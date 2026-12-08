import java.util.PriorityQueue;
import java.util.Scanner;

class Patient implements Comparable<Patient> {
    int id;
    String name;
    int priority;

    Patient(int id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    @Override
    public int compareTo(Patient p) {
        return this.priority - p.priority;
    }
}

public class HospitalEmergencyManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PriorityQueue<Patient> patients = new PriorityQueue<>();

        while (true) {
            System.out.println("\n===== Hospital Emergency Management =====");
            System.out.println("Priority Levels:");
            System.out.println("1 = Critical");
            System.out.println("2 = Serious");
            System.out.println("3 = Normal");
            System.out.println("\n1. Add Patient");
            System.out.println("2. Display Next Patient");
            System.out.println("3. Process Patient");
            System.out.println("4. Remove Treated Patient");
            System.out.println("5. Display All Waiting Patients");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Priority (1/2/3): ");
                    int priority = sc.nextInt();

                    patients.add(new Patient(id, name, priority));
                    System.out.println("Patient Added Successfully.");
                    break;

                case 2:
                    if (patients.isEmpty()) {
                        System.out.println("No Patients Waiting.");
                    } else {
                        Patient p = patients.peek();

                        System.out.println("Next Patient:");
                        System.out.println("ID: " + p.id);
                        System.out.println("Name: " + p.name);
                        System.out.println("Priority: " + p.priority);
                    }
                    break;

                case 3:
                    if (patients.isEmpty()) {
                        System.out.println("No Patients Available.");
                    } else {
                        Patient p = patients.peek();

                        System.out.println("Processing Patient:");
                        System.out.println("ID: " + p.id);
                        System.out.println("Name: " + p.name);
                        System.out.println("Priority: " + p.priority);
                    }
                    break;

                case 4:
                    if (patients.isEmpty()) {
                        System.out.println("No Patients to Remove.");
                    } else {
                        Patient p = patients.poll();

                        System.out.println("Patient Treated and Removed:");
                        System.out.println("ID: " + p.id);
                        System.out.println("Name: " + p.name);
                    }
                    break;

                case 5:
                    if (patients.isEmpty()) {
                        System.out.println("No Waiting Patients.");
                    } else {
                        System.out.println("Waiting Patients:");

                        for (Patient p : patients) {
                            System.out.println(
                                    "ID: " + p.id +
                                    ", Name: " + p.name +
                                    ", Priority: " + p.priority);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}