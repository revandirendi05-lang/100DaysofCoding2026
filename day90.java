import java.util.Scanner;

public class day90 {

    static void hitungLuas(int sisi) {
        int luas = sisi * sisi;

        System.out.println("Luas persegi: " + luas);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi: ");
        int angka = input.nextInt();

        hitungLuas(angka);
    }
}
