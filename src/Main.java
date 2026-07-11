import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main (String[] args){
        Random random = new Random();
        Scanner scan = new Scanner(System.in);

        int gizliSayi = random.nextInt(100) + 1;
        int toplamSure = 60;
        int tahmin;

        System.out.println("1 ile 100 arası bir sayı tuttuldu");
        System.out.println("Oyunu tamamlamak için süreniz: " + toplamSure);

        long baslangic = System.currentTimeMillis();



        do{
            System.out.println("Lütfen 1 ile 100 arası bir sayı söyleyiniz: ");
            tahmin = scan.nextInt();

            long suan = System.currentTimeMillis();

            long gecenSure = (suan - baslangic) / 1000;
            long kalanSure = toplamSure - gecenSure;

            if(gecenSure >= toplamSure){
                System.out.println("SÜRENİZ DOLDU KAYBETTİNİZ !!!");
                System.out.println("SİSTEMİN TUTTUĞU SAYI: " + gizliSayi );
                break;
            }

            if(tahmin == gizliSayi) {
                System.out.println("\nDOĞRU TAHMİN KAZANDINIZ !!!");
                break;
            }
            else {
                if(tahmin < gizliSayi)
                {
                    System.out.println("\nDÜŞÜK! LÜTFEN DAHA YÜKSEK BİR SAYI SÖYLEYİN");
                    System.out.println("Geçen süre: " + gecenSure);
                    System.out.println("kalan süre: " + kalanSure);
                }
                else{
                    System.out.println("\nYÜKSEK! LÜTFEN DAHA DÜŞÜK BİR SAYI SÖYLEYİN");
                    System.out.println("Geçen süre: " + gecenSure);
                    System.out.println("kalan süre: " + kalanSure);
                }
            }

        }

        while(tahmin != gizliSayi);

    }
}