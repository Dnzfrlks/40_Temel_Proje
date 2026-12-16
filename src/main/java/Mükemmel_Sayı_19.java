import java.util.Scanner;

public class Mükemmel_Sayı_19 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sayi, toplam = 0;

        System.out.print("Bir sayi girin: ");
        sayi = input.nextInt();

        for (int i = 1; i < sayi; i++) {
            if (sayi % i == 0) {
                toplam = toplam + i;
            }
        }

        if (toplam == sayi && sayi > 1) {
            System.out.println(sayi + " mukemmel sayidir.");
        } else {
            System.out.println(sayi + " mukemmel sayi degildir.");
        }
    }
    
}//girilen sayının kedisi hariç pozitif bölenlerinin toplamının sayıya eşit olması durumu
