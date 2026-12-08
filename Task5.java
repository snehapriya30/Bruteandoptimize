
import java.sql.*;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String user = "root";
        String password = "sneha955";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");
            System.out.print("Enter Product ID to Delete: ");
            int id = sc.nextInt();
            String checkSql = "SELECT * FROM products WHERE product_id = ?";

            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, id);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {

                System.out.println("\nProduct Found!");
                System.out.println("Product Name: " + rs.getString("product_name"));
                String sql = "DELETE FROM products WHERE product_id = ?";

                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                System.out.println("Affected Rows: " + rows);

                if (rows > 0) {
                    System.out.println("Product Deleted Successfully!");
                }

                ps.close();

            } else {
                System.out.println("Product ID Not Found! Deletion Failed.");
                System.out.println("Affected Rows: 0");
            }

            rs.close();
            checkPs.close();
            System.out.println("\n========== REMAINING PRODUCTS ==========");

            String displaySql = "SELECT * FROM products";

            Statement st = con.createStatement();
            ResultSet rs2 = st.executeQuery(displaySql);

            System.out.printf("%-5s %-15s %-15s %-10s %-10s%n",
                    "ID", "Name", "Category", "Price", "Quantity");

            System.out.println("------------------------------------------------------------");

            while (rs2.next()) {

                System.out.printf("%-5d %-15s %-15s %-10.2f %-10d%n",
                        rs2.getInt("product_id"),
                        rs2.getString("product_name"),
                        rs2.getString("category"),
                        rs2.getDouble("price"),
                        rs2.getInt("quantity"));
            }
            rs2.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
