import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ContactDirectory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<String, String> contacts = new HashMap<>();

        while (true) {
            System.out.println("\n===== Contact Directory =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Update Mobile Number");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display All Contacts");
            System.out.println("6. Check Contact Exists");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Contact Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Mobile Number: ");
                    String mobile = sc.nextLine();

                    contacts.put(name, mobile);
                    System.out.println("Contact Added Successfully.");
                    break;

                case 2:
                    System.out.print("Enter Contact Name: ");
                    name = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        System.out.println("Mobile Number: " + contacts.get(name));
                    } else {
                        System.out.println("Contact Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Contact Name: ");
                    name = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        System.out.print("Enter New Mobile Number: ");
                        mobile = sc.nextLine();

                        contacts.put(name, mobile);
                        System.out.println("Mobile Number Updated Successfully.");
                    } else {
                        System.out.println("Contact Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Contact Name: ");
                    name = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        contacts.remove(name);
                        System.out.println("Contact Deleted Successfully.");
                    } else {
                        System.out.println("Contact Not Found.");
                    }
                    break;

                case 5:
                    if (contacts.isEmpty()) {
                        System.out.println("No Contacts Available.");
                    } else {
                        System.out.println("\nContact List:");
                        for (Map.Entry<String, String> entry : contacts.entrySet()) {
                            System.out.println("Name: " + entry.getKey()
                                    + ", Mobile: " + entry.getValue());
                        }
                    }
                    break;

                case 6:
                    System.out.print("Enter Contact Name: ");
                    name = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        System.out.println("Contact Already Exists.");
                    } else {
                        System.out.println("Contact Does Not Exist.");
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