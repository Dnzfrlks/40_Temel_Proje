import java.util.Scanner;

public class Ekok_Hesaplama_15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input =  new Scanner(System.in);
        System.out.println("a: ");
        int a = input.nextInt();
        System.out.println("b: ");
        int b = input.nextInt();
        
        int ekok=0;
        for(int i = 1; i<=a*b ;i++){
            if(i%a==0 && i%b==0){
                ekok=i;
                break;// döngüden çık
                
            }
        }
              System.out.println("Ekok: " +ekok);
    }
    
}