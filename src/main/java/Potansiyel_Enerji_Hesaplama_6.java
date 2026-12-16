import java.util.Scanner;

public class Potansiyel_Enerji_Hesaplama_6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Kütleyi giriniz (kg): ");
        double m = input.nextDouble();

        System.out.print("Yüksekliği giriniz (m): ");
        double h = input.nextDouble();

        double enerji = m * 9.8 * h;

        System.out.println("Potansiyel Enerji: " + enerji + " Joule");
    }
    
}
