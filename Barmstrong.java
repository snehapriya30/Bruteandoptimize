    import java.util.Scanner;
    public class Barmstrong {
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

            int[] digits = new int[count];
            temp = n;

            for (int i = 0; i < count; i++) {
                digits[i] = temp % 10;
                temp /= 10;
            }

            int sum = 0;

            for (int i = 0; i < count; i++) {
                int power = 1;

                for (int j = 1; j <= count; j++) {
                    power *= digits[i];
                }

                sum += power;
            }

            if (sum == n)
                System.out.println("Armstrong Number");
            else
                System.out.println("Not Armstrong");
        }

        sc.close();
    }
}