import java.util.Scanner;

public class Mutlak_Değer_31 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Sayi giriniz: ");
        int N = input.nextInt();
        int mutlak;
    if(N>=0){
        mutlak = N;
        } 
    else{
        mutlak = (-1)*N;
        }
        System.out.println("Mutlak değeri yazdır: " + mutlak);
    }
    
}
