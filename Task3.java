import java.sql.*;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_db";
        String user = "root";
        String password = "sneha955";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");
            System.out.print("Enter Student ID to Search: ");
            int id = sc.nextInt();
            String sql = "SELECT * FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {

                System.out.println("\n===== STUDENT DETAILS =====");

                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Student Name: " + rs.getString("student_name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Marks: " + rs.getDouble("marks"));

            } else {
                System.out.println("Student Not Found!");
            }
            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
