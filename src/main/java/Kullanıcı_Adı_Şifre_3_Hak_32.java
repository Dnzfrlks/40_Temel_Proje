import java.util.Scanner;

public class Kullanıcı_Adı_Şifre_3_Hak_32 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner input =new Scanner(System.in);
         String kullanici,sifre ;
         int sayac=0;
        
         while(sayac<3){
            System.out.print("Kullanıcı:");
            kullanici=input.nextLine();
            System.out.print("Şifre:");
            sifre=input.nextLine();
            if(kullanici.equals("Deniz") && sifre.equals("12345")){
                System.out.println("Hoşgeldiniz");
                break;
             }
            else{
                System.out.println("Tekrar deneyiniz!");
            }
            sayac++;
        }
        if(sayac>=3){
            System.out.println("Bloke edildiniz");
        }
        
        
    }  
}

        
        

