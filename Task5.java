import java.util.*;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return name + " " + salary;
    }
}
public class Task5 {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Employee> map = new HashMap<>();

        while (true) {
            System.out.println("\n1.Add 2.Search 3.Update 4.Delete 5.Salary Above 50000 6.Display 7.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("ID Name Salary: ");
                int id = sc.nextInt();
                String name = sc.next();
                double salary = sc.nextDouble();

                if (map.containsKey(id))
                    System.out.println("ID Already Exists");
                else
                    map.put(id, new Employee(name, salary));
            }
            else if (ch == 2) {
                System.out.print("Enter ID: ");
                System.out.println(map.get(sc.nextInt()));
            }
            else if (ch == 3) {
                System.out.print("Enter ID and New Salary: ");
                int id = sc.nextInt();
                double salary = sc.nextDouble();

                if (map.containsKey(id))
                    map.get(id).salary = salary;
                else
                    System.out.println("Not Found");
            }
            else if (ch == 4) {
                System.out.print("Enter ID: ");
                System.out.println(map.remove(sc.nextInt()));
            }
            else if (ch == 5 || ch == 6) {
                for (Map.Entry<Integer, Employee> e : map.entrySet()) {
                    if (ch == 6 || e.getValue().salary > 50000)
                        System.out.println(e.getKey() + " " + e.getValue());
                }
            }
            else if (ch == 7) {
                break;
            }
        }
        sc.close();
    }
}
