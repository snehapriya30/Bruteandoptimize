import java.util.Scanner;
public class Osecond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            if (a[i] > largest) {
                second = largest;
                largest = a[i];
            } else if (a[i] > second && a[i] != largest) {
                second = a[i];
            }
        }

        if (second == Integer.MIN_VALUE)
            System.out.println("Second largest does not exist");
        else
            System.out.println("Second Largest = " + second);

        sc.close();
    }
}