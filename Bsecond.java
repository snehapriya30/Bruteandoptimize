import java.util.Scanner;
import java.util.Arrays;
public class Bsecond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        int largest = a[n - 1];
        boolean found = false;

        for (int i = n - 2; i >= 0; i--) {
            if (a[i] != largest) {
                System.out.println("Second Largest = " + a[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Second largest does not exist");
        }

        sc.close();
    }
}
