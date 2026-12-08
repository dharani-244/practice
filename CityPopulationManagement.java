import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class CityPopulationManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TreeMap<String, Long> cities = new TreeMap<>();

        while (true) {
            System.out.println("\n===== City Population Management =====");
            System.out.println("1. Add City");
            System.out.println("2. Update Population");
            System.out.println("3. Display Cities Alphabetically");
            System.out.println("4. Find City with Highest Population");
            System.out.println("5. Display Cities Above 10 Lakh Population");
            System.out.println("6. Search City");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter City Name: ");
                    String city = sc.nextLine();

                    System.out.print("Enter Population: ");
                    long population = sc.nextLong();

                    cities.put(city, population);
                    System.out.println("City Added Successfully.");
                    break;

                case 2:
                    System.out.print("Enter City Name: ");
                    city = sc.nextLine();

                    if (cities.containsKey(city)) {
                        System.out.print("Enter New Population: ");
                        population = sc.nextLong();

                        cities.put(city, population);
                        System.out.println("Population Updated Successfully.");
                    } else {
                        System.out.println("City Not Found.");
                    }
                    break;

                case 3:
                    if (cities.isEmpty()) {
                        System.out.println("No City Records Available.");
                    } else {
                        System.out.println("\nCities in Alphabetical Order:");

                        for (Map.Entry<String, Long> entry : cities.entrySet()) {
                            System.out.println(
                                    entry.getKey() + " : " + entry.getValue());
                        }
                    }
                    break;

                case 4:
                    if (cities.isEmpty()) {
                        System.out.println("No City Records Available.");
                    } else {
                        String highestCity = "";
                        long highestPopulation = 0;

                        for (Map.Entry<String, Long> entry : cities.entrySet()) {
                            if (entry.getValue() > highestPopulation) {
                                highestPopulation = entry.getValue();
                                highestCity = entry.getKey();
                            }
                        }

                        System.out.println("City with Highest Population: "
                                + highestCity);
                        System.out.println("Population: "
                                + highestPopulation);
                    }
                    break;

                case 5:
                    boolean found = false;

                    System.out.println("Cities Above 10 Lakh Population:");

                    for (Map.Entry<String, Long> entry : cities.entrySet()) {
                        if (entry.getValue() > 1000000) {
                            System.out.println(
                                    entry.getKey() + " : " + entry.getValue());
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Cities Found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter City Name: ");
                    city = sc.nextLine();

                    if (cities.containsKey(city)) {
                        System.out.println("Population: "
                                + cities.get(city));
                    } else {
                        System.out.println("City Not Found.");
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
