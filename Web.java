import java.util.Scanner;
import java.util.HashSet;
public class Web {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of orders: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();
        System.out.println("Enter order IDs:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            if (!set.add(a[i])) {
                duplicate.add(a[i]);
            }
        }
        if (duplicate.isEmpty()) {
            System.out.println("No Duplicate Order IDs");
        }
        else {
            System.out.println("Duplicate Order IDs:");
            for (int num : duplicate) {
                System.out.println(num);
            }
        }
        sc.close();
    }
}