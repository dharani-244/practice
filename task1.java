
    import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class task1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_db";
        String user = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            String query = "INSERT INTO students(student_name,email,department,marks) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            for (int i = 1; i <= 5; i++) {

                System.out.println("\nEnter Details for Student " + i);

                System.out.print("Student Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Marks: ");
                double marks = Double.parseDouble(sc.nextLine());

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student Record Inserted Successfully.");
                } else {
                    System.out.println("Failed to Insert Record.");
                }
            }

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

