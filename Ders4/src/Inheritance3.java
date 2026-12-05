public class Inheritance3 {
    public static void main(String[] args) {
        // Örnek kullanım
        Sedan sedan = new Sedan("5", "Toyota", "Corolla", "Beyaz", 5);
        sedan.bilgileriGoster();

        int stok = sedan.stokDurumu("Toyota", "Corolla", "Beyaz");
        System.out.println("Stok Adedi: " + stok);

        // Farklı bir arama (bulunamaz)
        int stok2 = sedan.stokDurumu("Ford", "Focus", "Siyah");
        System.out.println("Stok Adedi: " + stok2);
    }

    // Inner class'ları static yaptık ki main'den kolayca kullanılabilsin.
    static class Arac {
        String marka;
        String model;
        String renk;
        int adet;

        public Arac(String marka, String model, String renk, int adet) {
            this.marka = marka;
            this.model = model;
            this.renk = renk;
            this.adet = adet;
        }

        // Bu metot, verilen marka/model/renk ile bu nesnenin eşleşip eşleşmediğini kontrol eder.
        public int stokDurumu(String marka, String model, String renk) {
            if (this.marka.equals(marka) && this.model.equals(model) && this.renk.equals(renk)) {
                return this.adet;
            } else {
                System.out.println("Böyle bir araç bulunmamaktadır...");
                return 0;
            }
        }

        public void bilgileriGoster() {
            System.out.println("Araç Bilgileri : ");
            System.out.println("Marka : " + marka);
            System.out.println("Model : " + model);
            System.out.println("Renk : " + renk);
            System.out.println("Adet : " + adet);
        }
    }

    static class Sedan extends Arac {
        String koltukSayisi;

        public Sedan(String koltukSayisi, String marka, String model, String renk, int adet) {
            super(marka, model, renk, adet);
            this.koltukSayisi = koltukSayisi;
        }

        @Override
        public void bilgileriGoster() {
            super.bilgileriGoster();
            System.out.println("Koltuk Sayısı : " + koltukSayisi);
        }
    }


}