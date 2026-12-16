import java.util.Scanner;

public class Üs_Alma_11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

        System.out.print("Taban sayısını giriniz: ");
        double taban = input.nextDouble();

        System.out.print("Üs değerini giriniz: ");
        double us = input.nextDouble();

        double sonuc = Math.pow(taban, us);

        System.out.println("Sonuç: " + sonuc);
    }
    
}
