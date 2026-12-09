
import java.util.Scanner;

public class BilanganPrima {

    static boolean cekPrima(int angka, int pembagi) {
        if (pembagi == angka) {
            return true;
        }

        if (angka % pembagi == 0) {
            return false;
        }

        return cekPrima(angka, pembagi + 1);
    }

    static void tampilkanPrima(int n, int angka) {
        if (angka > n) {
            return;
        }

        if (angka >= 2 && cekPrima(angka, 2)) {
            System.out.print(angka + " ");
        }

        tampilkanPrima(n, angka + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan batas angka: ");
        int n = input.nextInt();

        System.out.println("Bilangan prima:");

        tampilkanPrima(n, 2);
    }
}
