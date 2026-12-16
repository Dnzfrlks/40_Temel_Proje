import java.util.Scanner;

public class Girilen_Sayıların_Tek_Toplam_9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Bir sayı giriniz: ");
        int sayi = input.nextInt();

        int toplam = 0;

        for (int i = 1; i <= sayi; i++) {

            if (i % 2 == 1) {
                toplam = toplam + i;
            }
        }

        System.out.println("Tek sayıların toplamı: " + toplam);
    }
    
}
