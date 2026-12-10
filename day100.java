import java.util.Scanner;

public class Game {
    public static void main(String[] args) {

        Scanner rr = new Scanner(System.in);

        int AR = 7;
        int t;
        
        for (int i = 1; i <= 3; i++) {

            System.out.println("\nKesempatan ke-" + i);
            System.out.print("Tebak angka : ");
            t = rr.nextInt();

            if (t == AR) {
                System.out.println("Selamat! Tebakan kamu benar!");
                break;
            } else {
                System.out.println("Tebakan kamu salah!");
            }
        }

        System.out.println("\nPermainan selesai!");

      
    }
}
