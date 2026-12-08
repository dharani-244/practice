import java.util.Scanner;
import java.util.Stack;

public class BrowserNavigationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<String> history = new Stack<>();

        while (true) {
            System.out.println("\n===== Browser Navigation System =====");
            System.out.println("1. Visit New URL");
            System.out.println("2. Back");
            System.out.println("3. Display Current Page");
            System.out.println("4. Display Navigation History");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter URL: ");
                    String url = sc.nextLine();

                    history.push(url);
                    System.out.println("Visited: " + url);
                    break;

                case 2:
                    if (history.isEmpty()) {
                        System.out.println("No Pages in History.");
                    } else if (history.size() == 1) {
                        System.out.println("No Previous Page Available.");
                    } else {
                        String currentPage = history.pop();
                        System.out.println("Back from: " + currentPage);
                        System.out.println("Current Page: " + history.peek());
                    }
                    break;

                case 3:
                    if (history.isEmpty()) {
                        System.out.println("No Page Currently Open.");
                    } else {
                        System.out.println("Current Page: " + history.peek());
                    }
                    break;

                case 4:
                    if (history.isEmpty()) {
                        System.out.println("No Browsing History Available.");
                    } else {
                        System.out.println("Navigation History:");

                        for (String page : history) {
                            System.out.println(page);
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
