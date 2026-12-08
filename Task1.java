import java.util.*;
class Student {
    int id;
    String name, dept;
    double marks;
    Student(int id, String name, String dept, double marks) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }
    public String toString() {
        return id + " " + name + " " + dept + " " + marks;
    }
}
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        while (true) {
            System.out.println("\n1.Add 2.Display 3.Search 4.Update 5.Delete 6.Above 80 7.Exit");
            int ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("ID Name Dept Marks: ");
                list.add(new Student(sc.nextInt(), sc.next(),
                        sc.next(), sc.nextDouble()));
            }
            else if (ch == 2) {
                for (Student s : list)
                    System.out.println(s);
            }
            else if (ch == 3 || ch == 4 || ch == 5) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                boolean found = false;
                for (int i = 0; i < list.size(); i++) {
                    Student s = list.get(i);
                    if (s.id == id) {
                        found = true;
                        if (ch == 3)
                            System.out.println(s);
                        else if (ch == 4) {
                            System.out.print("New Marks: ");
                            s.marks = sc.nextDouble();
                        }
                        else
                            list.remove(i);
                        break;
                    }
                }
                if (!found) System.out.println("Student Not Found");
            }
            else if (ch == 6) {
                for (Student s : list)
                    if (s.marks > 80)
                        System.out.println(s);
            }
            else if (ch == 7) {
                break;
            }
        }
    }
}
