import java.util.Scanner;

public class Dairenin_Alanı_Çevresi_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Dairenin yaricapini giriniz: ");
        double yaricap = input.nextDouble();

        double alan = Math.PI * yaricap * yaricap;
        double cevre = 2 * Math.PI * yaricap;

        System.out.println("Dairenin alani: " + alan);
        System.out.println("Dairenin cevresi: " + cevre);

    }
    
}
