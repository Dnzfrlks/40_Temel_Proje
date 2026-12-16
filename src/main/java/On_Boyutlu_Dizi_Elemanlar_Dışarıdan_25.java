import java.util.Scanner;

public class On_Boyutlu_Dizi_Elemanlar_Dışarıdan_25 {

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
        System.out.println(sayi[5]);//sayi[3]+sayi[5] 3 ve 5. indisin toplamı
    }
    
}
