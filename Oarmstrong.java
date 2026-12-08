import java.util.Scanner;
public class Oarmstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Not Armstrong");
        } else {
            int temp = n;
            int count = 0;

            while (temp > 0) {
                count++;
                temp /= 10;
            }

            if (n == 0) count = 1;

            temp = n;
            int sum = 0;

            while (temp > 0) {
                int digit = temp % 10;
                int power = 1;

                for (int i = 1; i <= count; i++) {
                    power *= digit;
                }

                sum += power;
                temp /= 10;
            }

            if (sum == n)
                System.out.println("Armstrong Number");
            else
                System.out.println("Not Armstrong");
        }

        sc.close();
    }
}