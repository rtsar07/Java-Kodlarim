import java.util.Base64;

public class Abstract2 {
    public static abstract class Sifreleyici{
        protected String anahtar;

        public Sifreleyici(String anahtar){
            this.anahtar = anahtar;
        }

        public abstract String sifrele(String metin);
        public abstract String coz(String sifreliM);
        public void anahtarGoster(){
            System.out.println("Kullanılan anahtar : " + anahtar);
        }
        public final void logKaydi(String mesaj){// değiştirilemez sabit fonksiyon
            System.out.println("[LOG]" + mesaj);
        }
        public static void bilgi(){
            System.out.println("Bu sınıf çeşitli şifreleme işlemleri için temel soyut sınıftır.");
        }
    }

    static class BasitBase64Sifreleyici extends Sifreleyici{
        public BasitBase64Sifreleyici(String metin){
            super(metin);
        }
        @Override
        public String sifrele(String metin){
            logKaydi("Metin şifreleniyor...");
            String birlesikMetin = metin + anahtar;
            return Base64.getEncoder().encodeToString(birlesikMetin.getBytes());
        }

        @Override
        public String coz(String sifreliM) {
            logKaydi("Metin çözülüyor...");
            byte[] cozulmus =  Base64.getDecoder().decode(sifreliM);
            String sonuc = new String(cozulmus);
            return sonuc.replace(anahtar,"");
        }

    }

    public static void main(String[] args) {
        Sifreleyici.bilgi();
        Sifreleyici sifreleyici = new BasitBase64Sifreleyici("GizliAnahtar123");

        sifreleyici.anahtarGoster();
        String sifreli = sifreleyici.sifrele("Merhaba Dünya");
        System.out.println("Şifreli metin : " + sifreli);

        String cozulmus = sifreleyici.coz(sifreli);
        System.out.println("Çözülmüş metin : " + cozulmus);

    }
}