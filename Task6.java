import java.sql.*;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/library_db";
        String user = "root";
        String password = "sneha955";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== LIBRARY BOOK MANAGEMENT =====");
                System.out.println("1. Insert New Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book by ID");
                System.out.println("4. Update Book Price and Copies");
                System.out.println("5. Delete Book");
                System.out.println("6. Display Available Books");
                System.out.println("7. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Book Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Available Copies: ");
                        int copies = sc.nextInt();

                        String insertSql = "INSERT INTO books(book_name, author, price, available_copies) VALUES (?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insertSql);

                        ps1.setString(1, name);
                        ps1.setString(2, author);
                        ps1.setDouble(3, price);
                        ps1.setInt(4, copies);

                        int result = ps1.executeUpdate();

                        if (result > 0) {
                            System.out.println("Book Inserted Successfully!");
                        }

                        ps1.close();
                        break;
                    case 2:
                        String selectSql = "SELECT * FROM books";

                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(selectSql);

                        System.out.println("\n========== ALL BOOKS ==========");

                        while (rs.next()) {
                            System.out.println("Book ID: " + rs.getInt("book_id"));
                            System.out.println("Book Name: " + rs.getString("book_name"));
                            System.out.println("Author: " + rs.getString("author"));
                            System.out.println("Price: " + rs.getDouble("price"));
                            System.out.println("Available Copies: " + rs.getInt("available_copies"));
                            System.out.println("--------------------------------");
                        }

                        rs.close();
                        st.close();
                        break;
                    case 3:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();

                        String searchSql = "SELECT * FROM books WHERE book_id = ?";

                        PreparedStatement ps2 = con.prepareStatement(searchSql);
                        ps2.setInt(1, id);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("\nBook Found!");
                            System.out.println("Book ID: " + rs2.getInt("book_id"));
                            System.out.println("Book Name: " + rs2.getString("book_name"));
                            System.out.println("Author: " + rs2.getString("author"));
                            System.out.println("Price: " + rs2.getDouble("price"));
                            System.out.println("Available Copies: " + rs2.getInt("available_copies"));
                        } else {
                            System.out.println("Book Not Found!");
                        }

                        rs2.close();
                        ps2.close();
                        break;
                    case 4:
                        System.out.print("Enter Book ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();

                        System.out.print("Enter New Available Copies: ");
                        int newCopies = sc.nextInt();

                        String updateSql = "UPDATE books SET price = ?, available_copies = ? WHERE book_id = ?";

                        PreparedStatement ps3 = con.prepareStatement(updateSql);

                        ps3.setDouble(1, newPrice);
                        ps3.setInt(2, newCopies);
                        ps3.setInt(3, updateId);

                        int updated = ps3.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Book Updated Successfully!");
                        } else {
                            System.out.println("Book ID Not Found!");
                        }

                        ps3.close();
                        break;
                    case 5:
                        System.out.print("Enter Book ID to Delete: ");
                        int deleteId = sc.nextInt();

                        String deleteSql = "DELETE FROM books WHERE book_id = ?";

                        PreparedStatement ps4 = con.prepareStatement(deleteSql);
                        ps4.setInt(1, deleteId);

                        int deleted = ps4.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Book Deleted Successfully!");
                        } else {
                            System.out.println("Book ID Not Found!");
                        }

                        ps4.close();
                        break;
                    case 6:
                        String availableSql = "SELECT * FROM books WHERE available_copies > 0";

                        Statement st2 = con.createStatement();
                        ResultSet rs3 = st2.executeQuery(availableSql);

                        System.out.println("\n========== AVAILABLE BOOKS ==========");

                        while (rs3.next()) {
                            System.out.println("Book ID: " + rs3.getInt("book_id"));
                            System.out.println("Book Name: " + rs3.getString("book_name"));
                            System.out.println("Author: " + rs3.getString("author"));
                            System.out.println("Price: " + rs3.getDouble("price"));
                            System.out.println("Available Copies: " + rs3.getInt("available_copies"));
                            System.out.println("--------------------------------");
                        }

                        rs3.close();
                        st2.close();
                        break;

                    case 7:
                        System.out.println("Thank You! Exiting Library Management.");
                        break;

                    default:
                        System.out.println("Invalid Choice! Try Again.");
                }

            } while (choice != 7);

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
