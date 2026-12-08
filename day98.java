
import java.util.Scanner;

public class Fibonacci {

    static int fibonacci(int n) {
        if (n == 1 || n == 2) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void main(String[] args) {
        Scanner rr = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = rr.nextInt();

        System.out.println("Deretan Fibonacci:");

        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}
