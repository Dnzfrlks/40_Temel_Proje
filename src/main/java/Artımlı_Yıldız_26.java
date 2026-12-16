import java.util.Scanner;

public class Artımlı_Yıldız_26 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("n: ");
        int n = input.nextInt();
        
        for (int j= 0; j<n; j++){
            
           for (int i=0 ;i<=j; i++) {
             System.out.print("*");
            }
             System.out.println();//alt satıra geçer
        }
    }
    
}
