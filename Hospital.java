import java.util.Scanner;
public class Hospital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of patients: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter sorted patient IDs:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter patient ID to search: ");
        int key = sc.nextInt();
        int low = 0;
        int high = n - 1;
        int found = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] == key) {
                found = mid;
                break;
            }
            else if (a[mid] < key) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        if (found != -1) {
            System.out.println("Patient ID Found");
            System.out.println("Index = " + found);
        }
        else {
            System.out.println("Patient ID Not Found");
        }
        sc.close();
    }
}