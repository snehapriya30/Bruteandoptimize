
import java.sql.*;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String user = "root";
        String password = "sneha955";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT =====");
                System.out.println("1. Register New Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient by ID");
                System.out.println("4. Update Doctor Name and Fee");
                System.out.println("5. Delete Patient");
                System.out.println("6. Display Patients by Doctor");
                System.out.println("7. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Patient Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Disease: ");
                        String disease = sc.nextLine();

                        System.out.print("Enter Doctor Name: ");
                        String doctor = sc.nextLine();

                        System.out.print("Enter Consultation Fee: ");
                        double fee = sc.nextDouble();

                        String insertSql = "INSERT INTO patients(patient_name, age, disease, doctor_name, consultation_fee) VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insertSql);

                        ps1.setString(1, name);
                        ps1.setInt(2, age);
                        ps1.setString(3, disease);
                        ps1.setString(4, doctor);
                        ps1.setDouble(5, fee);

                        int result = ps1.executeUpdate();

                        if (result > 0) {
                            System.out.println("Patient Registered Successfully!");
                        }

                        ps1.close();
                        break;
                    case 2:
                        String selectSql = "SELECT * FROM patients";

                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(selectSql);

                        System.out.println("\n========== ALL PATIENT RECORDS ==========");

                        while (rs.next()) {
                            System.out.println("Patient ID: " + rs.getInt("patient_id"));
                            System.out.println("Patient Name: " + rs.getString("patient_name"));
                            System.out.println("Age: " + rs.getInt("age"));
                            System.out.println("Disease: " + rs.getString("disease"));
                            System.out.println("Doctor Name: " + rs.getString("doctor_name"));
                            System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
                            System.out.println("--------------------------------");
                        }

                        rs.close();
                        st.close();
                        break;
                    case 3:
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();

                        String searchSql = "SELECT * FROM patients WHERE patient_id = ?";

                        PreparedStatement ps2 = con.prepareStatement(searchSql);
                        ps2.setInt(1, id);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("\nPatient Found!");
                            System.out.println("Patient ID: " + rs2.getInt("patient_id"));
                            System.out.println("Patient Name: " + rs2.getString("patient_name"));
                            System.out.println("Age: " + rs2.getInt("age"));
                            System.out.println("Disease: " + rs2.getString("disease"));
                            System.out.println("Doctor Name: " + rs2.getString("doctor_name"));
                            System.out.println("Consultation Fee: " + rs2.getDouble("consultation_fee"));
                        } else {
                            System.out.println("Patient Not Found!");
                        }

                        rs2.close();
                        ps2.close();
                        break;
                    case 4:
                        System.out.print("Enter Patient ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Doctor Name: ");
                        String newDoctor = sc.nextLine();

                        System.out.print("Enter New Consultation Fee: ");
                        double newFee = sc.nextDouble();

                        String updateSql = "UPDATE patients SET doctor_name = ?, consultation_fee = ? WHERE patient_id = ?";

                        PreparedStatement ps3 = con.prepareStatement(updateSql);

                        ps3.setString(1, newDoctor);
                        ps3.setDouble(2, newFee);
                        ps3.setInt(3, updateId);

                        int updated = ps3.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Patient Details Updated Successfully!");
                        } else {
                            System.out.println("Patient ID Not Found!");
                        }

                        ps3.close();
                        break;
                    case 5:
                        System.out.print("Enter Patient ID to Delete: ");
                        int deleteId = sc.nextInt();

                        String deleteSql = "DELETE FROM patients WHERE patient_id = ?";

                        PreparedStatement ps4 = con.prepareStatement(deleteSql);
                        ps4.setInt(1, deleteId);

                        int deleted = ps4.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Patient Record Deleted Successfully!");
                        } else {
                            System.out.println("Patient ID Not Found!");
                        }

                        ps4.close();
                        break;
                    case 6:
                        System.out.print("Enter Doctor Name: ");
                        String doctorName = sc.nextLine();

                        String doctorSql = "SELECT * FROM patients WHERE doctor_name = ?";

                        PreparedStatement ps5 = con.prepareStatement(doctorSql);
                        ps5.setString(1, doctorName);

                        ResultSet rs3 = ps5.executeQuery();

                        System.out.println("\n========== PATIENTS TREATED BY " + doctorName + " ==========");

                        boolean found = false;

                        while (rs3.next()) {
                            found = true;

                            System.out.println("Patient ID: " + rs3.getInt("patient_id"));
                            System.out.println("Patient Name: " + rs3.getString("patient_name"));
                            System.out.println("Age: " + rs3.getInt("age"));
                            System.out.println("Disease: " + rs3.getString("disease"));
                            System.out.println("Doctor Name: " + rs3.getString("doctor_name"));
                            System.out.println("Consultation Fee: " + rs3.getDouble("consultation_fee"));
                            System.out.println("--------------------------------");
                        }

                        if (!found) {
                            System.out.println("No Patients Found for This Doctor!");
                        }

                        rs3.close();
                        ps5.close();
                        break;

                    case 7:
                        System.out.println("Thank You! Exiting Hospital Management.");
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
