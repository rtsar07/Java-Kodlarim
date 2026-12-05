import java.util.ArrayList;
import java.util.List;

public class ListOrnek {
    public static void main(String[] args) {
        BankaHesap hesap1 = new BankaHesap("Talha", "12345");

        hesap1.ParaYatir(1000);
        hesap1.ParaCek(300);
        hesap1.HesapBilgileriniGoster();
        hesap1.HesapHareketleriniGoster();
    }

    public static class BankaHesap {
        String hesapad;
        String hesapno;
        double bakiye;
        List<String> hareketler;

        public BankaHesap(String hesapad, String hesapno) {
            this.hesapad = hesapad;
            this.hesapno = hesapno;
            this.bakiye = 0;
            this.hareketler = new ArrayList<>();
        }

        public void ParaYatir(double miktar) {
            if (miktar > 0) {
                bakiye += miktar;
                hareketler.add("+" + miktar + " TL yatırıldı.");
            } else {
                System.out.println("Geçersiz miktar !!!");
            }
        }

        public void ParaCek(double miktar) {
            if (miktar > 0 && miktar <= bakiye) {
                bakiye -= miktar;
                hareketler.add("-" + miktar + " TL çekildi.");
            } else {
                System.out.println("Geçersiz veya yetersiz bakiye !!!");
            }
        }

        public void HesapBilgileriniGoster() {
            System.out.println("Hesap adı : " + hesapad);
            System.out.println("Hesap no  : " + hesapno);
            System.out.println("Bakiye    : " + bakiye + " TL");
        }

        public void HesapHareketleriniGoster() {
            System.out.println("\nHESAP HAREKETLERİ:");
            for (String hareket : hareketler) { // ✅ isim değişti
                System.out.println(hareket);
            }
        }
    }
}