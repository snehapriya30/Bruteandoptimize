import java.util.Scanner;
import java.util.HashMap;
public class Oarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        System.out.print("Enter number of queries: ");
        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            System.out.print("Enter element to search: ");
            int key = sc.nextInt();

            System.out.println("Frequency = " + map.getOrDefault(key, 0));
        }

        sc.close();
    }
}