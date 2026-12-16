import java.util.Scanner;

public class Asal_Sayı_Kontrolü_18 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sayi;
        boolean asal = true;

        System.out.print("Bir sayi girin: ");
        sayi = input.nextInt();

        if (sayi <= 1) {
            asal = false;
        } else {
            for (int i = 2; i < sayi; i++) {
                if (sayi % i == 0) {
                    asal = false;
                    break;
                }
            }
        }

        if (asal) {
            System.out.println(sayi + " asal sayidir.");
        } else {
            System.out.println(sayi + " asal sayi degildir.");
        }
    }
    
}
