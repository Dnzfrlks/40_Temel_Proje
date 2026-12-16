import java.util.Scanner;


public class Basamak_Sayısı_40 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("sayı gir: ");
        int N = input.nextInt();
        int sayac = 0;
        
        while(N>0){
            N = N/10;
            sayac = sayac + 1; // sayac++;
        }
        
        System.out.println("basamak sayısı: " + sayac);
    }
    
}
