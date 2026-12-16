import java.util.Scanner;

public class N_Faktöriyel_37 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Sayi giriniz: ");
        int N = input.nextInt();
        int product = 1;
        int sayi = 1;
    while(sayi<=N){
        product = product * sayi;
        sayi = sayi + 1;
    }
    System.out.println("Faktoriyel:" + product);

    }
    
}
