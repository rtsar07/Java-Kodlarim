public class Interface {

    static class Karakter {
        protected String isim;
        protected int can;
        protected int guc;

        public Karakter(String isim, int can, int guc) {
            this.isim = isim;
            this.can = can;
            this.guc = guc;
            System.out.println("Karakter oluşturuldu: ");
        }

        public void BilgileriGoster() {
            System.out.println("İsim: " + isim);
            System.out.println("Can: " + can);
            System.out.println("Güç: " + guc);
        }

        interface SaldırıYenetegi { // interface ile olulturulan metodu
            // alt sınıfta kullanmak için implements kullanırız
            // alt sınıfa inerfaceli metodu implements ettiysek
            // kullanmak zorundayızdır
            void saldir();
        }

        interface CanDegistirilebilir {
            void canAzalt(int miktar);
            void canArttir(int miktar);
        }


        // bu class oyuncu oldu ğu için saldırabilir ve canında azalma yada arttırma olabilir
        static class Oyuncu extends Karakter implements SaldırıYenetegi, CanDegistirilebilir {
            private int seviye;

            public Oyuncu(String isim, int can, int guc, int seviye) {
                super(isim, can, guc);
                this.seviye = seviye;
                System.out.println("Oyuncu oluşturuldu: ");
            }

            @Override // interface metodunu kullanmısız
            public void saldir() {
                System.out.println(isim + " saldırıyor! Seviye: " + seviye + ", Güç: " + guc);
            }

            @Override
            public void canAzalt(int miktar) {
                can -= miktar;
                if (can < 0) can = 0;
                System.out.println(isim + " canı " + miktar + " azaldı. Kalan can: " + can);
            }

            @Override
            public void canArttir(int miktar) {
                can += miktar;
                System.out.println(isim + " canı " + miktar + " arttı. Toplam can: " + can);
            }

            public void seviyeAtla() {
                seviye++;
                guc += 10;
                System.out.println(isim + " seviye atladı! Yeni seviye: " + seviye + ", Yeni güç: " + guc);
            }
        }
        // burada sadece saldırıyı implements etmişiz çünkü zombinin canı artıp azalamaz
        static class Zombi extends Karakter implements SaldırıYenetegi {
            private String tur;

            public Zombi(String isim, int can, int guc, String tur) {
                super(isim, can, guc);
                this.tur = tur;
                System.out.println("Zombi oluşturuldu: ");
            }

            @Override
            public void saldir() {
                System.out.println(isim + " (" + tur + ") saldırıyor! AAAAAAAAAAA!");
            }

            public void turBilgisiGoster() {
                System.out.println(isim + " Zombi Türü: " + tur);
            }
        }

    }

    public static void main(String[] args) {
        // bu tanımlama önemli
        // üstsınıf.altsınıf  değikenadı = new üstsınıf.altsınıf(parametreler) ;
        Karakter.Oyuncu oyuncu1 = new Karakter.Oyuncu("Lord Kamil ab", 100, 50, 1);
        Karakter.Zombi zombi1 = new Karakter.Zombi("Çığırtkan", 80, 40, "Yavaş Zombi");

        System.out.println();
        oyuncu1.BilgileriGoster();
        oyuncu1.saldir();
        oyuncu1.canAzalt(30);
        oyuncu1.canArttir(20);
        oyuncu1.seviyeAtla();
        System.out.println();

        zombi1.BilgileriGoster();
        zombi1.saldir();
        zombi1.turBilgisiGoster();
        System.out.println();

    }

}