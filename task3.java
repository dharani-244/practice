
    import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class task3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(url, username, password);

            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();

            String query = "SELECT * FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n===== Student Details =====");
                System.out.println("Student ID   : "
                        + rs.getInt("student_id"));
                System.out.println("Student Name : "
                        + rs.getString("student_name"));
                System.out.println("Email        : "
                        + rs.getString("email"));
                System.out.println("Department   : "
                        + rs.getString("department"));
                System.out.println("Marks        : "
                        + rs.getDouble("marks"));

            } else {
                System.out.println("Student not found.");
            }

            rs.close();
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}

