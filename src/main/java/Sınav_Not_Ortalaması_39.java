import java.util.Scanner;
public class Sınav_Not_Ortalaması_39 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int not=0 ;
        int toplam =0;
        int sayac = -1;
        
        while(not>=0 && not<=100){    
           toplam += not;
           sayac++;
           System.out.println("Not giriniz: ");
           not = input.nextInt();
           
        }
       double ort =(double)toplam/sayac;//(double) demek sonucun küsuratlı çıkmasına yardımcı olur olmazsa tam sayı çıkar
       System.out.println("Ortalama: "+ort);
    }
    
}