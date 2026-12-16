import java.util.Scanner;

public class İkilik_Sistemi_Onluk_Tabanda_Gösterme_29 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner input =  new Scanner(System.in);
         System.out.println("Sayı giriniz: ");
         int n = input.nextInt();
         
         int sum=0;
         int k =0;
         
         while(n>0){
              int digit = n % 10;

            sum += digit * Math.pow(2, k);

            n = n / 10;

            k++;
         }
         System.out.println("onluk gösterim: " + sum);
    }
    
}
