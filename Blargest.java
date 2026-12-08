import java.util.Scanner;
public class Blargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = Math.abs(sc.nextInt());
        int[] digits = new int[10];
        int count = 0;
        if (n == 0) {
            digits[count++] = 0;
        }
        while (n > 0) {
            digits[count++] = n % 10;
            n = n / 10;
        }
        int max = digits[0];
        for (int i = 1; i < count; i++) {
            if (digits[i] > max) {
                max = digits[i];
            }
        }
        System.out.println("Largest digit = " + max);
        sc.close();
    }
}