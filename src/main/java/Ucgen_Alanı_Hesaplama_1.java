import java.util.Scanner;  // (taban*yükseklik)/2

public class Ucgen_Alanı_Hesaplama_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Taban uzunlugunu giriniz: ");
        int taban = input.nextInt();

        System.out.println("Yuksekligi giriniz: ");
        int yukseklik = input.nextInt();

        int alan = (taban * yukseklik) / 2;

        System.out.println("Ucgenin alani: " + alan);
    
        
    }
    
}
