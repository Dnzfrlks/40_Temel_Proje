import java.util.Scanner;
import java.util.Random;


public class Rastgele_Üretilmiş_N_Tane_Sayının_Ortalaması_35 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Random rnd = new Random();
         Scanner input= new Scanner(System.in);
          
        System.out.print("Kaç tane sayı üretilecek: ");
        int n = input.nextInt();

        int toplam = 0;

        for(int i = 0; i < n; i++) {

            toplam += (int) Math.round(1 + (100-1)*rnd.nextDouble());//rnd.nextInt(1,101);
            
        }

        double ortalama = (double) toplam / n;

        System.out.println("Ortalama: " + ortalama);
    }
    
}
