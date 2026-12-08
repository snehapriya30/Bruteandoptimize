import java.util.Scanner;

public class BDuplicate{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        boolean duplicate = false;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) {
                    duplicate = true;
                    break;
                }
            }
        }

        if (duplicate)
            System.out.println("Duplicates Found");
        else
            System.out.println("No Duplicates");

        sc.close();
    }
}