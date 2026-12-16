import java.util.Scanner;

public class Fibonacci_Dizisi_16 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Kaç terim istiyorsunuz: ");
        int n = input.nextInt();

        long a = 0;
        long b = 1;

        for (int i = 1; i <= n; i++) {

            System.out.print(a + " ");

            long toplam = a + b;
            a = b;
            b = toplam;
        }
    }
}