import java.sql.*;
import java.util.Scanner;
public class Task1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/student_d";
        String user = "root";
        String password = "sneha955";
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected Successfully!");
            String sql = "INSERT INTO students(student_name, email, department, marks) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            for (int i = 1; i <= 5; i++) {
                System.out.println("\nEnter Student " + i + " Details");
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Email: ");
                String email = sc.nextLine();
                System.out.print("Enter Department: ");
                String department = sc.nextLine();
                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();
                sc.nextLine();
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);
                int result = ps.executeUpdate();
                if (result > 0) {
                    System.out.println("Student Inserted Successfully!");
                } else {
                    System.out.println("Student Insertion Failed!");
                }
            }
            ps.close();
            con.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
