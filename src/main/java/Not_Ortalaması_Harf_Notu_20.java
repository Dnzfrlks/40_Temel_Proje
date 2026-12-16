import java.util.Scanner;

public class Not_Ortalaması_Harf_Notu_20 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

        

        System.out.print("1. sinav notunu girin: ");
        double not1 = input.nextDouble();

        System.out.print("2. sinav notunu girin: ");
        double not2 = input.nextDouble();

        System.out.print("3. sinav notunu girin: ");
        double not3 = input.nextDouble();

        double ortalama = (not1 + not2 + not3) / 3;

        System.out.println("Ortalama: " + ortalama);

        if (ortalama >= 90) {
            System.out.println("Harf notu: AA");
        } else if (ortalama >= 80) {
            System.out.println("Harf notu: BA");
        } else if (ortalama >= 70) {
            System.out.println("Harf notu: BB");
        } else if (ortalama >= 60) {
            System.out.println("Harf notu: CB");
        } else if (ortalama >= 50) {
            System.out.println("Harf notu: CC");
        } else {
            System.out.println("Harf notu: FF");
        }

    }
    
}
