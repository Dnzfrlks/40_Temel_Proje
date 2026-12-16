import java.util.Scanner;
public class Pozitif_Tam_Sayılarda_Üs_Alma_İşlemi_33 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("a: ");
        int a = input.nextInt();
        System.out.println("b: ");
        int b = input.nextInt();
        
        int sonuc = 1;
        for(int i = 1 ; i<=b; i++){
            sonuc *= a;// sonuc=sonux*a
        }
        System.out.println("a"+"^"+"b: "+sonuc);
                
    }
    
}
