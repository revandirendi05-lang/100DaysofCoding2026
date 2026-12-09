
import java.util.Scanner;

public class BilanganPrima {
    public static void main(String[] args) {
        Scanner rr = new Scanner(System.in);

        System.out.print("Masukkan batas angka: ");
        int n = rr.nextInt();

        System.out.println("Bilangan prima dari 1 sampai " + n + ":");

        for (int i = 2; i <= n; i++) {
            int jumlah = 0;

            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    jumlah++;
                }
            }

            if (jumlah == 2) {
                System.out.print(i + " ");
            }
        }
    }
}
