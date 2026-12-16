import java.util.Scanner;

public class Kürenin_Yüzeyalanı_Hacmi_5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double yaricap, alan, hacim;

        System.out.print("Kurenin yaricapini giriniz: ");
        yaricap = input.nextDouble();

        alan = 4 * Math.PI * yaricap * yaricap;
        
        hacim = (4 * Math.PI * yaricap * yaricap * yaricap) / 3;

        System.out.println("Kurenin yuzey alani: " + alan);
        System.out.println("Kurenin hacmi: " + hacim);
    }
    
}
