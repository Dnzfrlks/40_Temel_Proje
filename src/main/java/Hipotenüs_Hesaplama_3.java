import java.util.Scanner;

public class Hipotenüs_Hesaplama_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Birinci dik kenari giriniz: ");
        double a = input.nextDouble();

        System.out.println("Ikinci dik kenari giriniz: ");
        double b = input.nextDouble();

        double hipotenus = Math.sqrt(a * a + b * b);

        System.out.println("Hipotenus: " + hipotenus);
    }
    
}
