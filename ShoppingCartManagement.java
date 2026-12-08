import java.util.ArrayList;
import java.util.Scanner;

class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotal() {
        return price * quantity;
    }
}

public class ShoppingCartManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();

        while (true) {

            System.out.println("\n===== Shopping Cart Management =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Product Quantity");
            System.out.println("4. Calculate Total Amount");
            System.out.println("5. Display Shopping Cart");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    cart.add(new Product(name, price, quantity));

                    System.out.println("Product Added Successfully.");
                    break;

                case 2:
                    sc.nextLine();

                    System.out.print("Enter Product Name to Remove: ");
                    name = sc.nextLine();

                    boolean removed = false;

                    for (Product p : cart) {
                        if (p.name.equalsIgnoreCase(name)) {
                            cart.remove(p);
                            removed = true;
                            System.out.println("Product Removed Successfully.");
                            break;
                        }
                    }

                    if (!removed) {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 3:
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    name = sc.nextLine();

                    boolean found = false;

                    for (Product p : cart) {
                        if (p.name.equalsIgnoreCase(name)) {

                            System.out.print("Enter New Quantity: ");
                            p.quantity = sc.nextInt();

                            System.out.println("Quantity Updated Successfully.");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 4:
                    double totalAmount = 0;

                    for (Product p : cart) {
                        totalAmount += p.getTotal();
                    }

                    System.out.println("Total Cart Amount = ₹" + totalAmount);
                    break;

                case 5:
                    if (cart.isEmpty()) {
                        System.out.println("Shopping Cart is Empty.");
                    } else {

                        System.out.println("\n===== Shopping Cart =====");

                        for (Product p : cart) {
                            System.out.println(
                                    "Product: " + p.name +
                                    ", Price: ₹" + p.price +
                                    ", Quantity: " + p.quantity +
                                    ", Total: ₹" + p.getTotal());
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
