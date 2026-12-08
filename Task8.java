
import java.sql.*;
import java.util.Scanner;
import java.math.BigDecimal;

public class Task8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String user = "root";
        String password = "sneha955";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== BANKING TRANSACTION MANAGEMENT =====");
                System.out.println("1. Create New Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Account Number: ");
                        String accNo = sc.nextLine();

                        System.out.print("Enter Initial Balance: ");
                        BigDecimal balance = sc.nextBigDecimal();

                        if (balance.compareTo(BigDecimal.ZERO) < 0) {
                            System.out.println("Balance Cannot Be Negative!");
                            break;
                        }

                        String insertSql = "INSERT INTO accounts(account_holder, account_number, balance) VALUES (?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insertSql);

                        ps1.setString(1, name);
                        ps1.setString(2, accNo);
                        ps1.setBigDecimal(3, balance);

                        int result = ps1.executeUpdate();

                        if (result > 0) {
                            System.out.println("Account Created Successfully!");
                        }

                        ps1.close();
                        break;
                    case 2:
                        String selectSql = "SELECT * FROM accounts";

                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(selectSql);

                        System.out.println("\n========== ALL BANK ACCOUNTS ==========");

                        while (rs.next()) {
                            System.out.println("Account ID: " + rs.getInt("account_id"));
                            System.out.println("Account Holder: " + rs.getString("account_holder"));
                            System.out.println("Account Number: " + rs.getString("account_number"));
                            System.out.println("Balance: " + rs.getBigDecimal("balance"));
                            System.out.println("--------------------------------");
                        }

                        rs.close();
                        st.close();
                        break;
                    case 3:
                        System.out.print("Enter Account Number: ");
                        String searchNo = sc.nextLine();

                        String searchSql = "SELECT * FROM accounts WHERE account_number = ?";

                        PreparedStatement ps2 = con.prepareStatement(searchSql);
                        ps2.setString(1, searchNo);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("\nAccount Found!");
                            System.out.println("Account ID: " + rs2.getInt("account_id"));
                            System.out.println("Account Holder: " + rs2.getString("account_holder"));
                            System.out.println("Account Number: " + rs2.getString("account_number"));
                            System.out.println("Balance: " + rs2.getBigDecimal("balance"));
                        } else {
                            System.out.println("Account Not Found!");
                        }

                        rs2.close();
                        ps2.close();
                        break;
                    case 4:
                        System.out.print("Enter Account Number: ");
                        String depositNo = sc.nextLine();

                        System.out.print("Enter Deposit Amount: ");
                        BigDecimal deposit = sc.nextBigDecimal();

                        if (deposit.compareTo(BigDecimal.ZERO) <= 0) {
                            System.out.println("Enter a Valid Deposit Amount!");
                            break;
                        }

                        String depositSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

                        PreparedStatement ps3 = con.prepareStatement(depositSql);

                        ps3.setBigDecimal(1, deposit);
                        ps3.setString(2, depositNo);

                        int deposited = ps3.executeUpdate();

                        if (deposited > 0) {
                            System.out.println("Money Deposited Successfully!");
                        } else {
                            System.out.println("Account Not Found!");
                        }

                        ps3.close();
                        break;
                    case 5:
                        System.out.print("Enter Account Number: ");
                        String withdrawNo = sc.nextLine();

                        System.out.print("Enter Withdrawal Amount: ");
                        BigDecimal withdraw = sc.nextBigDecimal();

                        if (withdraw.compareTo(BigDecimal.ZERO) <= 0) {
                            System.out.println("Enter a Valid Withdrawal Amount!");
                            break;
                        }

                        String withdrawSql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ? AND balance >= ?";

                        PreparedStatement ps4 = con.prepareStatement(withdrawSql);

                        ps4.setBigDecimal(1, withdraw);
                        ps4.setString(2, withdrawNo);
                        ps4.setBigDecimal(3, withdraw);

                        int withdrawn = ps4.executeUpdate();

                        if (withdrawn > 0) {
                            System.out.println("Money Withdrawn Successfully!");
                        } else {
                            System.out.println("Account Not Found or Insufficient Balance!");
                        }

                        ps4.close();
                        break;

                    case 6:
                        System.out.println("Thank You! Exiting Banking System.");
                        break;

                    default:
                        System.out.println("Invalid Choice! Try Again.");
                }

            } while (choice != 6);

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
