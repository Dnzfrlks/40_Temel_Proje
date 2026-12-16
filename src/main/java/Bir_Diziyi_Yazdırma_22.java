import java.util.Scanner;

public class Bir_Diziyi_Yazdırma_22 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int[] sayi = new int[10];
        for (int i=0; i<10; i++){
            System.out.print((i+1)+" inci sayi: ");
            sayi[i] = input.nextInt();
            
        }
        for (int i =0; i<sayi.length; i++){
            System.out.println(i+" inci indisli eleman: "+sayi[i]);
   
    }
  }
    
}
