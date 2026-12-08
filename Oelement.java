import java.util.Scanner;
import java.util.HashMap;
public class Oelement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        HashMap<Integer, Integer> map = new HashMap<>();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (map.get(a[i]) > 1) {
                System.out.println("First Repeating Element = " + a[i]);
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("No Repeating Element");

        sc.close();
    }
}