import java.util.Scanner;

public class Hız_Hesaplama_17 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

        System.out.print("Alinan yolu girin (km): ");
        double yol = input.nextDouble();

        System.out.print("Gecen sureyi girin (saat): ");
        double sure = input.nextDouble();

        double hiz = yol / sure;

        System.out.println("Ortalama hiz: " + hiz + " km/saat");
    }
    
}
