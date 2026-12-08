
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class task4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(url, username, password);

            System.out.print("Enter Employee ID: ");
            int employeeId = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double newSalary = sc.nextDouble();

            String query =
                    "UPDATE employees SET salary = ? WHERE employee_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Salary updated successfully.");
            } else {
                System.out.println("Employee ID not found.");
            }

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
} 

