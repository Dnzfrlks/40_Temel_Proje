import java.util.Scanner;

public class Dizideki_Elemanların_Toplamı_23 {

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
        int toplam = 0;
        for (int i =0; i<sayi.length; i++){
            toplam += sayi[i];
        }
        System.out.println("toplam: "+toplam);
    }
    
}
