import java.util.Scanner;
public class Opalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int temp = n;
        int divisor = 1;

        if (n < 0) {
            System.out.println("Not Palindrome");
        } else {
            while (temp / divisor >= 10) {
                divisor *= 10;
            }

            boolean palindrome = true;

            while (temp > 0) {
                int first = temp / divisor;
                int last = temp % 10;

                if (first != last) {
                    palindrome = false;
                    break;
                }

                temp = (temp % divisor) / 10;
                divisor /= 100;
            }

            if (palindrome)
                System.out.println("Palindrome");
            else
                System.out.println("Not Palindrome");
        }

        sc.close();
    }
}