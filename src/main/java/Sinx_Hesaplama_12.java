import java.util.Scanner;

public class Sinx_Hesaplama_12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        System.out.print("x: ");
        int x = input.nextInt();
        System.out.println("K: ");
        int K = input.nextInt();
        double sum = 0;

        for(int k=0; k<=K; k++){
            int fact = 1;
            for(int i=1; i<=(2*k+1); i++){
                fact = fact*i;
            }
                sum +=(double) Math.pow(-1,k)*Math.pow(x,2*k+1)/fact;//2k+1 !
        }
           System.out.println("sonuç: " +sum);
    }
    
}
