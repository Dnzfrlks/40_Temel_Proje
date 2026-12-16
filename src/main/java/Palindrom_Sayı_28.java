import java.util.Scanner;

public class Palindrom_Sayı_28 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        
        System.out.print("Bir sayi girin: ");
        int sayi = input.nextInt();
        
        int  tersSayi = 0;
        int orijinalSayi = sayi;

        while (sayi > 0) {
            int kalan = sayi % 10;
            tersSayi = tersSayi * 10 + kalan;
            sayi = sayi / 10;
        }

        if (orijinalSayi == tersSayi) {
            System.out.println(orijinalSayi + " palindrom sayıdır");
        } 
        else {
            System.out.println(orijinalSayi + " palindrom sayı değildir");
        }

    }
}

