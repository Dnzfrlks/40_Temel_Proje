import java.util.Random;
import java.util.Scanner;

public class Rastgele_Sayı_Bulma_Oyunu_34 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Random rnd = new Random();
         Scanner input= new Scanner(System.in);
         
         int lb =1; int ub =100;
         
         int gercek = (int) Math.round(lb + (ub-lb)*rnd.nextDouble());//0-100 arası rastgele sayı üretir // lb alt sayı  ub üst sayı // round yuvarlama 1,23=1 gibi
         // int gercek = rnd.nextInt(1,101);    0-100 arası sayı üretir buda 101 dahil edilmez
         int tahmin;
         int sayac =0;
         
         do{
             System.out.print("Sayı giriniz: ");
             tahmin = input.nextInt();
             if(tahmin>gercek){
                 System.out.println("Daha küçük bir sayı: ");
             }
             else if(tahmin<gercek){
                 System.out.println("Daha büyük bir sayı: ");
             }
             sayac++;
         } while(tahmin != gercek); //!= eşit olmadığı anlamına gelir
         System.out.println("Tebrikler! " +sayac+ "kadar denemede buldunuz!");      
  
    }
}
