import java.util.Scanner;

public class Kinetik_Enerji_Hesaplama_7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Kütleyi giriniz: ");
        double m = input.nextDouble();

        System.out.print("Hızı giriniz: ");
        double v = input.nextDouble();

        double enerji = 0.5 * m * v * v;

        System.out.println("Kinetik Enerji: " + enerji);
    }
    
}
