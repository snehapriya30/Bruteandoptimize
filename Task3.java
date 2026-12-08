import java.util.*;
public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<String> emails = new HashSet<>();

        while (true) {
            System.out.println("\n1.Add 2.Search 3.Remove 4.Display 5.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter email: ");
                String email = sc.next().toLowerCase();

                if (emails.add(email))
                    System.out.println("Added");
                else
                    System.out.println("Duplicate Email");
            }
            else if (ch >= 2 && ch <= 3) {
                System.out.print("Enter email: ");
                String email = sc.next().toLowerCase();

                if (ch == 2)
                    System.out.println(emails.contains(email) ? "Found" : "Not Found");
                else
                    System.out.println(emails.remove(email) ? "Removed" : "Not Found");
            }
            else if (ch == 4) {
                System.out.println(emails);
            }
            else if (ch == 5) {
                break;
            }
        }
        sc.close();
    }
}
