import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Product {
    String name;
    double price;
    int stock;

    Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
}

public class ProductInventoryManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Product> inventory = new HashMap<>();

        while (true) {
            System.out.println("\n===== Product Inventory Management =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Stock Quantity");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Display Products with Stock Below 10");
            System.out.println("5. Calculate Total Inventory Value");
            System.out.println("6. Display All Products");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock Quantity: ");
                    int stock = sc.nextInt();

                    inventory.put(id, new Product(name, price, stock));
                    System.out.println("Product Added Successfully.");
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    if (inventory.containsKey(id)) {
                        System.out.print("Enter New Stock Quantity: ");
                        stock = sc.nextInt();

                        inventory.get(id).stock = stock;
                        System.out.println("Stock Updated Successfully.");
                    } else {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    if (inventory.containsKey(id)) {
                        Product p = inventory.get(id);

                        System.out.println("Product ID: " + id);
                        System.out.println("Name: " + p.name);
                        System.out.println("Price: ₹" + p.price);
                        System.out.println("Stock: " + p.stock);
                    } else {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 4:
                    boolean found = false;

                    System.out.println("Products with Stock Below 10:");

                    for (Map.Entry<Integer, Product> entry : inventory.entrySet()) {
                        Product p = entry.getValue();

                        if (p.stock < 10) {
                            System.out.println(
                                    "ID: " + entry.getKey() +
                                    ", Name: " + p.name +
                                    ", Stock: " + p.stock);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Products Found.");
                    }
                    break;

                case 5:
                    double totalValue = 0;

                    for (Product p : inventory.values()) {
                        totalValue += p.price * p.stock;
                    }

                    System.out.println("Total Inventory Value = ₹" + totalValue);
                    break;

                case 6:
                    if (inventory.isEmpty()) {
                        System.out.println("No Products Available.");
                    } else {
                        System.out.println("\nProduct Details:");

                        for (Map.Entry<Integer, Product> entry : inventory.entrySet()) {
                            Product p = entry.getValue();

                            System.out.println(
                                    "ID: " + entry.getKey() +
                                    ", Name: " + p.name +
                                    ", Price: ₹" + p.price +
                                    ", Stock: " + p.stock);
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
