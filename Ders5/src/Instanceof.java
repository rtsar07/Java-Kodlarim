public class Instanceof {

    static class Arac {
        String model;
        int hiz;

        Arac(String model, int hiz) {
            this.model = model;
            this.hiz = hiz;
        }

        void hareketEt() {
            System.out.println(model + " aracı hareket ediyor.");
        }
    }

    static class Bisiklet extends Arac {
        boolean elektrikli;

        Bisiklet(String model, int hiz, boolean elektrikli) {
            super(model, hiz);
            this.elektrikli = elektrikli;
        }

        void pedalCevir() {
            System.out.println(model + " pedal çevriliyor");
        }

        void elektrikliSurus() {
            if (elektrikli) {
                System.out.println(model + " elektrikli modda sürülüyor");
            } else {
                System.out.println(model + " manuel modda sürülüyor");
            }
        }
    }

    static class Scooter extends Arac {
        int pil;

        Scooter(String model, int hiz, int pil) {
            super(model, hiz);
            this.pil = pil;
        }

        public void PilDurumu() {
            System.out.println(model + " pil seviyesi : %" + pil);
        }

        void elektrikliSurus() {
            if (pil > 10) {
                System.out.println(model + " elektrikli scooter sürülüyor.");
            } else {
                System.out.println(model + " pil seviyesi düşük, şarj edin!");
            }
        }
    }

    static class AracBakim {
        void bakimYap(Arac arac) {
            System.out.println("Bakım işlemi başladı: " + arac.model);

            if (arac instanceof Bisiklet) { // instanceof
                // hangi alt sınıfa ait olduğunu bulmak için kullanılır
                // çünkü her alt sınıfın metodu farklıdır
                // fonksiyona girilen Arac tipli arac , bisiklet alt sınıfına mı ait ?
                Bisiklet bisiklet = (Bisiklet) arac; // downcasting
                // üst sınıf nesnesini alt sınıfa çevirmek için kullanılır
                // alt sınıfa ait metod ve özelliklere erşmek için kullanılır
                System.out.println("Bisiklet bakımı yapılıyor.");
                bisiklet.pedalCevir();
                bisiklet.elektrikliSurus();
                System.out.println("Fren kontrolü yapıldı.");
            } else if (arac instanceof Scooter) {
                Scooter scooter = (Scooter) arac;
                System.out.println("Scooter bakımı yapılıyor.");
                scooter.PilDurumu();
                scooter.elektrikliSurus();
            } else {
                System.out.println("Genel araç bakımı yapılıyor.");
            }

            System.out.println("Bakım işlemi tamamlandı. ");
            System.out.println("\n--------------------\n");
        }
    }

    public static void main(String[] args) {
        Arac[] araclar = {new Bisiklet("mountanebike",25,false)
                ,new Scooter("Xiaomi M365" , 30 ,80),
                new Bisiklet("E-Bike",35,true),
                new Scooter("Segway" , 28 , 5),
                new Arac("Genel arac-ç" ,40)};

        AracBakim aracBakim = new AracBakim();
        for (Arac arac : araclar) {
            arac.hareketEt();
            aracBakim.bakimYap(arac);
        }

    }
}