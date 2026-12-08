import java.util.*;
public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> map = new HashMap<>();

        while (true) {
            System.out.println("\n1.Add 2.Update 3.Search 4.Highest 5.Average 6.Pass 7.Display 8.Exit");
            int ch = sc.nextInt();

            if (ch == 1 || ch == 2) {
                System.out.print("Name and Marks: ");
                String name = sc.next();
                int marks = sc.nextInt();

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid Marks");
                }
                else if (ch == 1 && map.containsKey(name)) {
                    System.out.println("Already Exists");
                }
                else {
                    map.put(name, marks);
                    System.out.println("Saved");
                }
            }
            else if (ch == 3) {
                System.out.print("Enter Name: ");
                String name = sc.next();
                System.out.println(map.containsKey(name) ?
                        map.get(name) : "Not Found");
            }
            else if (ch == 4) {
                if (map.isEmpty()) {
                    System.out.println("No Records");
                } else {
                    String topper = "";
                    int max = -1;

                    for (String name : map.keySet()) {
                        if (map.get(name) > max) {
                            max = map.get(name);
                            topper = name;
                        }
                    }

                    System.out.println("Topper: " + topper + " Marks: " + max);
                }
            }
            else if (ch == 5) {
                if (map.isEmpty()) {
                    System.out.println("No Records");
                } else {
                    int total = 0;
                    for (int m : map.values())
                        total += m;

                    System.out.println("Average: " + (double) total / map.size());
                }
            }
            else if (ch == 6 || ch == 7) {
                for (String name : map.keySet()) {
                    if (ch == 7 || map.get(name) >= 35)
                        System.out.println(name + " " + map.get(name));
                }
            }
            else if (ch == 8) {
                break;
            }
        }
        sc.close();
    }
}
