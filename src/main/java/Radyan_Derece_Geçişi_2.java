import java.util.Scanner;

public class Radyan_Derece_Geçişi_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Derece degerini giriniz: ");
        double derece = input.nextDouble();

        double radyan = derece * Math.PI / 180;

        System.out.println("Radyan degeri: " + radyan);

        System.out.println("Radyan degerini giriniz: ");
        radyan = input.nextDouble();

        derece = radyan * 180 / Math.PI;

        System.out.println("Derece degeri: " + derece);

    }
    
}
