public class Inheritance4 {

    // Üst sınıf (base class)
    static class Cihaz {
        String marka;
        String model;

        // Parametreli constructor
        Cihaz(String marka, String model) {
            this.marka = marka;
            this.model = model;
        }

        void ac() {
            System.out.println("Cihaz açılıyor...");
        }

        void cihazBilgileriGoster() {
            System.out.println("Marka: " + marka + " | Model: " + model);
        }
    }

    // Alt sınıf (subclass)
    static class AkilliTelefon extends Cihaz {

        // Alt sınıf constructor'ı, üst sınıf constructor'ını çağırmalı
        AkilliTelefon(String marka, String model) {
            super(marka, model);
        }

        // Override doğru yere konmalı, constructor içine değil!
        @Override
        void ac() {
            System.out.println(marka + " " + model + " akıllı telefon açılıyor ve ana ekran yükleniyor...");
        }
    }

    static class DizustuBilgisayar extends Cihaz {
        DizustuBilgisayar(String marka, String model) {
            super(marka, model);

        }
        @Override
        void ac() {
            System.out.println(marka + " " + model + " dizüstü bilgisayar açılıyor ve ana işletim sistemi yükleniyor...");
        }
    }

    public static void main(String[] args) {

        Cihaz[] cihazlar = {new AkilliTelefon("Samsung" ,"AA") ,
                new DizustuBilgisayar("ASUS" , "AB")} ;

        for(Cihaz cihaz : cihazlar) {
            cihaz.cihazBilgileriGoster();
            cihaz.ac();
            System.out.println("-------------------------");

        }


    }
}