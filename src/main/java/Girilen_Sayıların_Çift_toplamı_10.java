import java.util.Scanner;

public class Girilen_Sayıların_Çift_toplamı_10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Bir sayı giriniz: ");
        int sayi = input.nextInt();

        int toplam = 0;

        for (int i = 1; i <= sayi; i++) {

            if (i % 2 == 0) {
                toplam = toplam + i;
            }
        }

        System.out.println("Çift sayıların toplamı: " + toplam);
    }
    
}
