import java.util.Scanner;

public class Vize_Final_Hesaplama_38 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("vize notu giriniz: ");
        int vize = input.nextInt();
        
        System.out.println("Final notunu giriniz: ");
        int finalnotu = input.nextInt();
        
        double ortalama = (vize*0.4 + finalnotu*0.6);
        
        System.out.println("Ortalamanız: " + ortalama);
        if (ortalama>=50){
        System.out.println("geçti: ");
        }
        else{
        System.out.println("kaldı: ");
        }
    }
    
}
