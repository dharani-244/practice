
import java.sql.*;
import java.util.Scanner;

public class task5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(url, username, password);

            System.out.print("Enter Product ID to Delete: ");
            int productId = sc.nextInt();

            String checkQuery =
                    "SELECT * FROM products WHERE product_id = ?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkQuery);

            checkPs.setInt(1, productId);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {

                String deleteQuery =
                        "DELETE FROM products WHERE product_id = ?";

                PreparedStatement deletePs =
                        con.prepareStatement(deleteQuery);

                deletePs.setInt(1, productId);

                int rowsAffected = deletePs.executeUpdate();

                System.out.println("Rows Affected: "
                        + rowsAffected);

                if (rowsAffected > 0) {
                    System.out.println("Product Deleted Successfully.");
                }

                deletePs.close();

            } else {
                System.out.println("Product ID Not Found.");
            }

            rs.close();
            checkPs.close();

            System.out.println("\n===== Remaining Products =====");

            Statement st = con.createStatement();

            ResultSet result =
                    st.executeQuery("SELECT * FROM products");

            System.out.printf("%-5s %-15s %-15s %-10s %-10s\n",
                    "ID", "NAME", "CATEGORY", "PRICE", "QTY");

            while (result.next()) {

                System.out.printf("%-5d %-15s %-15s %-10.2f %-10d\n",
                        result.getInt("product_id"),
                        result.getString("product_name"),
                        result.getString("category"),
                        result.getDouble("price"),
                        result.getInt("quantity"));
            }

            result.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}

