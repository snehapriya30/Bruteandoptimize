import java.sql.*;
public class Task2 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company_d";
        String user = "root";
        String password = "sneha955";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");

            Statement st = con.createStatement();

            String sql = "SELECT * FROM employees";

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n========== EMPLOYEE DETAILS ==========");

            System.out.printf("%-5s %-15s %-15s %-15s %-10s%n",
                    "ID", "Name", "Designation", "Department", "Salary");

            System.out.println("--------------------------------------------------------------");

            while (rs.next()) {

                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                String designation = rs.getString("designation");
                String department = rs.getString("department");
                double salary = rs.getDouble("salary");

                System.out.printf("%-5d %-15s %-15s %-15s %-10.2f%n",
                        id, name, designation, department, salary);
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
