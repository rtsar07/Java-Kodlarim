public class Abstract {
    // Abstract(soyut sınıf)
    // tek başına nesnesi oluşturulamaz

    public static abstract class Odeme{// soyut sınıf
        public double miktar ;

        public Odeme(double miktar){
            this.miktar = miktar;
        }

        public abstract void odemeYap(); // soyut metot
        // alt sınıflar bu metodu kendine has biçimde kullanmak zorundadır

        public void odemeBilgisiniGoster(){
            System.out.println("Ödenecek tutar : " + miktar);
        }
    }
    static class KrediKartiOdeme extends Odeme{
        private String kartNumarasi ;
        public KrediKartiOdeme(double miktar , String kartNumarasi){
            super(miktar);
            this.kartNumarasi = kartNumarasi;
        }

        @Override
        public void odemeYap() {
            System.out.println("Kredi kartı (" + kartNumarasi + ") ile " + miktar + " TL ödeme yapıldı.");

        }
    }
    static class NakitOdeme extends Odeme{
        public NakitOdeme(double miktar){
            super(miktar);
        }
        @Override
        public void odemeYap() {
            System.out.println(miktar + " TL nakit ödendi");
        }
    }
    public static void main(String[] args) {
        Odeme odeme1 = new KrediKartiOdeme(520.75,"1234-5678-9012-4444");
        odeme1.odemeBilgisiniGoster();
        odeme1.odemeYap();

        Odeme odeme2 = new NakitOdeme(100.00);
        odeme2.odemeBilgisiniGoster();
        odeme2.odemeYap();

    }
}