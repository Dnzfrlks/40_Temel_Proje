import java.util.Scanner;
public class Vektör_Hesaplama_21 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int[] a = {5,3,8,4,2};
        int[] b = {3,5,2,1,2};
        int[] c = new int[5];
        
        //iki vektörün toplamı
        for (int i=0; i<c.length; i++){
            c[i] = a[i] + b[i];
        }
        
         //skalar multiplication skaler çarpım
        int k = 3;
        int[] d = new int[5];

        for (int i = 0; i < d.length; i++) {
            d[i] = k * c[i];
        }
        
        //dot product vektörel çarpım
        int dot = 0;
        for (int i = 0; i < 5; i++) {
             dot += a[i] * b[i];
        }
        
        
        // Sonuçları yazdırma
        System.out.println("İki vektörün toplamı:");

        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + " ");
        }

        System.out.println("\nSkaler çarpım:");

        for (int i = 0; i < d.length; i++) {
            System.out.print(d[i] + " ");
        }
        System.out.println("\nDot Product: " + dot);
  }
}