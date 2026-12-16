import java.util.Scanner;

public class Cosx_Hesaplama_13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("n: ");
        int n = input.nextInt();
        System.out.println("x: ");
        int x = input.nextInt();
        double sum = 0;

        for(int k=0; k<=n; k++){
            int fact = 1;
            for(int i=1; i<=2*k; i++){
                fact = fact*i;
            }
        
                sum += Math.pow(-1,k+2)*Math.pow(x, 2*k)/fact;
        }
           System.out.println("sonuç: " +sum);
    }
    
}
