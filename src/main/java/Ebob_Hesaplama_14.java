import java.util.Scanner;

public class Ebob_Hesaplama_14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("a: ");
        int a = input.nextInt();
        System.out.println("b: ");
        int b = input.nextInt();
        
        int ebob =1;    
        for(int i = 1; i<=a && i<=b; i++){
            if(a%i==0 && b%i==0){
                ebob=i;
            }
                     
                 }
        System.out.println("Ebob:" +ebob);
    }
    
}
