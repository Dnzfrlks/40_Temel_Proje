import java.util.Scanner;

public class Boşluklu_Yıldız_30 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("n: ");
        int n = input.nextInt();
        
        for (int j= 0; j<n; j++){ //(j=1; j<=n; j++)
            
           for (int i=0 ;i<=n;i++) {
               if(i==j) {
             System.out.print("*");
           }
               else {
                   System.out.print(" ");
               }
            }
             System.out.println();//alt satıra geçer
        }
    }
    
}
