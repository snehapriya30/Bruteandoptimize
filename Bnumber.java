    import java.util.Scanner;
    public class Bnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int[] a = new int[n - 1];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n - 1; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 1; i <= n; i++) {
            boolean found = false;

            for (int j = 0; j < n - 1; j++) {
                if (a[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Missing Number = " + i);
                break;
            }
        }

        sc.close();
    }
}
