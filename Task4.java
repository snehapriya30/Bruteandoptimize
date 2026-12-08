import java.util.*;
public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> students = new HashSet<>();
        while (true) {
            System.out.println("\n1.Register 2.Check 3.Cancel 4.Total 5.Display 6.Exit");
            int ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Student ID: ");
                System.out.println(students.add(sc.nextInt()) ?
                        "Registered" : "Already Registered");
            }
            else if (ch == 2 || ch == 3) {
                System.out.print("Student ID: ");
                int id = sc.nextInt();
                if (ch == 2)
                    System.out.println(students.contains(id) ? "Registered" : "Not Registered");
                else
                    System.out.println(students.remove(id) ? "Cancelled" : "Not Found");
            }
            else if (ch == 4) {
                System.out.println("Total Participants: " + students.size());
            }
            else if (ch == 5) {
                System.out.println(students);
            }
            else if (ch == 6) {
                break;
            }
        }
    }
}
