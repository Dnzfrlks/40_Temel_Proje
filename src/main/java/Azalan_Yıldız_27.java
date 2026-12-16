import java.util.Scanner;

public class Azalan_Yıldız_27 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.print("n: ");
        int n = input.nextInt();
        
        for (int j= 0; j<n; j++){ //j=1, j<=n; j++ hoca böyle yapmış
            
           for (int i=n ;i>j; i= i-1) {//i=1;i<=n-j+1; i++ hoca böyle yaomış
             System.out.print("*");
            }
             System.out.println();//alt satıra geçer
        }
    }
    
}
