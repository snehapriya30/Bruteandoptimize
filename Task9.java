
import java.sql.*;
import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/course_db";
        String user = "root";
        String password = "sneha955";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== ONLINE COURSE ENROLLMENT =====");
                System.out.println("1. Insert Enrollment");
                System.out.println("2. Display All Enrollments");
                System.out.println("3. Search Enrollment by Email");
                System.out.println("4. Update Amount Paid");
                System.out.println("5. Delete Enrollment");
                System.out.println("6. Display Students with Pending Fees");
                System.out.println("7. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Course Name: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Course Fee: ");
                        double fee = sc.nextDouble();

                        System.out.print("Enter Amount Paid: ");
                        double paid = sc.nextDouble();

                        if (fee < 0 || paid < 0 || paid > fee) {
                            System.out.println("Invalid Fee or Amount Paid!");
                            break;
                        }

                        String status = (paid == fee) ? "Paid" : "Pending";

                        String insertSql = "INSERT INTO enrollments(student_name, email, course_name, course_fee, amount_paid, status) VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insertSql);

                        ps1.setString(1, name);
                        ps1.setString(2, email);
                        ps1.setString(3, course);
                        ps1.setDouble(4, fee);
                        ps1.setDouble(5, paid);
                        ps1.setString(6, status);

                        int result = ps1.executeUpdate();

                        if (result > 0) {
                            System.out.println("Enrollment Added Successfully!");
                            System.out.println("Payment Status: " + status);
                        }

                        ps1.close();
                        break;
                    case 2:
                        String selectSql = "SELECT * FROM enrollments";

                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(selectSql);

                        System.out.println("\n========== ALL ENROLLMENTS ==========");

                        while (rs.next()) {
                            System.out.println("Enrollment ID: " + rs.getInt("enrollment_id"));
                            System.out.println("Student Name: " + rs.getString("student_name"));
                            System.out.println("Email: " + rs.getString("email"));
                            System.out.println("Course Name: " + rs.getString("course_name"));
                            System.out.println("Course Fee: " + rs.getDouble("course_fee"));
                            System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
                            System.out.println("Status: " + rs.getString("status"));
                            System.out.println("--------------------------------");
                        }

                        rs.close();
                        st.close();
                        break;
                    case 3:
                        System.out.print("Enter Student Email: ");
                        String searchEmail = sc.nextLine();

                        String searchSql = "SELECT * FROM enrollments WHERE email = ?";

                        PreparedStatement ps2 = con.prepareStatement(searchSql);
                        ps2.setString(1, searchEmail);

                        ResultSet rs2 = ps2.executeQuery();

                        boolean found = false;

                        while (rs2.next()) {
                            found = true;

                            System.out.println("\nEnrollment Found!");
                            System.out.println("Enrollment ID: " + rs2.getInt("enrollment_id"));
                            System.out.println("Student Name: " + rs2.getString("student_name"));
                            System.out.println("Email: " + rs2.getString("email"));
                            System.out.println("Course Name: " + rs2.getString("course_name"));
                            System.out.println("Course Fee: " + rs2.getDouble("course_fee"));
                            System.out.println("Amount Paid: " + rs2.getDouble("amount_paid"));
                            System.out.println("Status: " + rs2.getString("status"));
                        }

                        if (!found) {
                            System.out.println("Enrollment Not Found!");
                        }

                        rs2.close();
                        ps2.close();
                        break;
                    case 4:
                        System.out.print("Enter Enrollment ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Amount Paid: ");
                        double newPaid = sc.nextDouble();

                        String updateSql = "UPDATE enrollments SET amount_paid = ?, status = CASE WHEN ? = course_fee THEN 'Paid' ELSE 'Pending' END WHERE enrollment_id = ? AND ? >= 0 AND ? <= course_fee";

                        PreparedStatement ps3 = con.prepareStatement(updateSql);

                        ps3.setDouble(1, newPaid);
                        ps3.setDouble(2, newPaid);
                        ps3.setInt(3, updateId);
                        ps3.setDouble(4, newPaid);
                        ps3.setDouble(5, newPaid);

                        int updated = ps3.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Amount Paid Updated Successfully!");
                        } else {
                            System.out.println("Invalid Enrollment ID or Payment Amount!");
                        }

                        ps3.close();
                        break;
                    case 5:
                        System.out.print("Enter Enrollment ID to Delete: ");
                        int deleteId = sc.nextInt();

                        String deleteSql = "DELETE FROM enrollments WHERE enrollment_id = ?";

                        PreparedStatement ps4 = con.prepareStatement(deleteSql);
                        ps4.setInt(1, deleteId);

                        int deleted = ps4.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Enrollment Deleted Successfully!");
                        } else {
                            System.out.println("Enrollment Not Found!");
                        }

                        ps4.close();
                        break;
                    case 6:
                        String pendingSql = "SELECT * FROM enrollments WHERE amount_paid < course_fee";

                        Statement st2 = con.createStatement();
                        ResultSet rs3 = st2.executeQuery(pendingSql);

                        System.out.println("\n========== STUDENTS WITH PENDING FEES ==========");

                        boolean pendingFound = false;

                        while (rs3.next()) {
                            pendingFound = true;

                            System.out.println("Enrollment ID: " + rs3.getInt("enrollment_id"));
                            System.out.println("Student Name: " + rs3.getString("student_name"));
                            System.out.println("Email: " + rs3.getString("email"));
                            System.out.println("Course Name: " + rs3.getString("course_name"));
                            System.out.println("Course Fee: " + rs3.getDouble("course_fee"));
                            System.out.println("Amount Paid: " + rs3.getDouble("amount_paid"));
                            System.out.println("Pending Amount: " +
                                    (rs3.getDouble("course_fee") - rs3.getDouble("amount_paid")));
                            System.out.println("Status: " + rs3.getString("status"));
                            System.out.println("--------------------------------");
                        }

                        if (!pendingFound) {
                            System.out.println("No Pending Fees Found!");
                        }

                        rs3.close();
                        st2.close();
                        break;

                    case 7:
                        System.out.println("Thank You! Exiting Course Enrollment System.");
                        break;

                    default:
                        System.out.println("Invalid Choice! Try Again.");
                }

            } while (choice != 7);

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
