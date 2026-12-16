import java.util.Scanner;

public class Dizideki_Çift_Tek_İndisli_Elemanların_Toplamı_24 {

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
        int oddsum=0, evensum=0;// int oddsum=0; int evensum =0
        for (int i =0; i<10; i++){
            if(i%2==0){
                evensum += sayi[i];
            }
            else{
                oddsum += sayi[i];
            }
    }
    System.out.println("tek toplam: "+ oddsum);
    System.out.println("çift toplam: "+ evensum);
}
}
