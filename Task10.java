
import java.sql.*;
import java.util.Scanner;

public class Task10 {

    static final String URL = "jdbc:mysql://localhost:3306/vehicle_db";
    static final String USER = "root";
    static final String PASSWORD = "sneha955";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            int choice;

            do {
                System.out.println("\n===== VEHICLE SERVICE MANAGEMENT =====");
                System.out.println("1. Register Vehicle Service");
                System.out.println("2. Display All Services");
                System.out.println("3. Search by Vehicle Number");
                System.out.println("4. Update Service Status");
                System.out.println("5. Update Service Charges");
                System.out.println("6. Delete Completed Service");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Vehicle Number: ");
                        String number = sc.nextLine();

                        System.out.print("Enter Vehicle Model: ");
                        String model = sc.nextLine();

                        System.out.print("Enter Service Type: ");
                        String type = sc.nextLine();

                        System.out.print("Enter Service Charge: ");
                        double charge = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Service Status: ");
                        String status = sc.nextLine();

                        if (charge < 0) {
                            System.out.println("Charge cannot be negative!");
                            break;
                        }

                        String insert = "INSERT INTO vehicle_services " +
                                "(customer_name, vehicle_number, vehicle_model, " +
                                "service_type, service_charge, service_status) " +
                                "VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insert);

                        ps1.setString(1, name);
                        ps1.setString(2, number);
                        ps1.setString(3, model);
                        ps1.setString(4, type);
                        ps1.setDouble(5, charge);
                        ps1.setString(6, status);

                        ps1.executeUpdate();

                        System.out.println("Vehicle service registered successfully!");
                        break;

                    case 2:
                        String select = "SELECT * FROM vehicle_services";

                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(select);

                        System.out.println("\n===== ALL SERVICE RECORDS =====");

                        while (rs.next()) {
                            System.out.println(
                                "ID: " + rs.getInt("service_id") +
                                " | Customer: " + rs.getString("customer_name") +
                                " | Vehicle: " + rs.getString("vehicle_number") +
                                " | Model: " + rs.getString("vehicle_model") +
                                " | Service: " + rs.getString("service_type") +
                                " | Charge: " + rs.getDouble("service_charge") +
                                " | Status: " + rs.getString("service_status")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter Vehicle Number: ");
                        String searchNumber = sc.nextLine();

                        String search = "SELECT * FROM vehicle_services WHERE vehicle_number = ?";

                        PreparedStatement ps2 = con.prepareStatement(search);
                        ps2.setString(1, searchNumber);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            do {
                                System.out.println("Service ID: " + rs2.getInt("service_id"));
                                System.out.println("Customer: " + rs2.getString("customer_name"));
                                System.out.println("Vehicle: " + rs2.getString("vehicle_number"));
                                System.out.println("Model: " + rs2.getString("vehicle_model"));
                                System.out.println("Service Type: " + rs2.getString("service_type"));
                                System.out.println("Charge: " + rs2.getDouble("service_charge"));
                                System.out.println("Status: " + rs2.getString("service_status"));
                            } while (rs2.next());
                        } else {
                            System.out.println("Vehicle service record not found!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Service ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Service Status: ");
                        String newStatus = sc.nextLine();

                        String updateStatus =
                                "UPDATE vehicle_services SET service_status = ? WHERE service_id = ?";

                        PreparedStatement ps3 = con.prepareStatement(updateStatus);
                        ps3.setString(1, newStatus);
                        ps3.setInt(2, id);

                        int rows1 = ps3.executeUpdate();

                        if (rows1 > 0) {
                            System.out.println("Service status updated successfully!");
                        } else {
                            System.out.println("Service ID not found!");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Service ID: ");
                        int serviceId = sc.nextInt();

                        System.out.print("Enter New Service Charge: ");
                        double newCharge = sc.nextDouble();

                        if (newCharge < 0) {
                            System.out.println("Charge cannot be negative!");
                            break;
                        }

                        String updateCharge =
                                "UPDATE vehicle_services SET service_charge = ? WHERE service_id = ?";

                        PreparedStatement ps4 = con.prepareStatement(updateCharge);
                        ps4.setDouble(1, newCharge);
                        ps4.setInt(2, serviceId);

                        int rows2 = ps4.executeUpdate();

                        if (rows2 > 0) {
                            System.out.println("Service charge updated successfully!");
                        } else {
                            System.out.println("Service ID not found!");
                        }
                        break;

                    case 6:
                        System.out.print("Enter Service ID to delete: ");
                        int deleteId = sc.nextInt();

                        String delete =
                                "DELETE FROM vehicle_services WHERE service_id = ? " +
                                "AND LOWER(service_status) = 'completed'";

                        PreparedStatement ps5 = con.prepareStatement(delete);
                        ps5.setInt(1, deleteId);

                        int rows3 = ps5.executeUpdate();

                        if (rows3 > 0) {
                            System.out.println("Completed service record deleted!");
                        } else {
                            System.out.println("Record not found or service is not completed!");
                        }
                        break;

                    case 7:
                        System.out.println("Thank you! Application closed.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 7);

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
