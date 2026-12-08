import java.util.Scanner;
import java.util.HashSet;
public class Oduplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        HashSet<Integer> set = new HashSet<>();

        boolean duplicate = false;

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            if (!set.add(a[i])) {
                duplicate = true;
            }
        }

        if (duplicate)
            System.out.println("Duplicates Found");
        else
            System.out.println("No Duplicates");

        sc.close();
    }
}