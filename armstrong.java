import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter= ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("thappu");
            sc.close();
            return;
        }

        int org = n;
        int temp = n;
        int count = 0;

        // Count digits of n (handles 0 -> count = 1)
        do {
            count++;
            temp /= 10;
        } while (temp != 0);

        temp = n;
        int sum = 0;

        // Calculate sum of each digit raised to 'count' using integer math
        while (temp != 0) {
            int digit = temp % 10;
            int power = 1;
            for (int i = 0; i < count; i++) {
                power *= digit;
            }
            sum += power;
            temp /= 10;
        }

        if (sum == org) {
            System.out.println("crt");
        } else {
            System.out.println("thappu");
        }

        sc.close();
    }
}
