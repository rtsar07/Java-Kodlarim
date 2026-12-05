public class Encapsulation {
    public static void main(String[] args) {
        Ogrenci ogr1 = new Ogrenci("Talha", 19, 85);
        ogr1.BilgileriGoster();

        ogr1.setNot(95);
        ogr1.BilgileriGoster();


    }

    public static class Ogrenci {
        String ad;
        int yas;
        int not;

        public Ogrenci(String ad, int yas, int not) {
            this.ad = ad;
            this.yas = yas;
            this.not = not;
        }

        public String getAd() {
            return ad;
        }

        public void setAd(String ad) {
            this.ad = ad;
        }

        public int getYas() {
            return yas;
        }

        public void setYas(int yas) {
            this.yas = yas;
        }

        public int getNot() {
            return not;
        }

        public void setNot(int not) {
            if (not <= 100 && not >= 0) {
                this.not = not;
            } else {
                System.out.println("Geçersiz not! (0-100 arası olmalı)");
            }
        }

        public void BilgileriGoster() { // ← burada dönüş türü 'void' olmalı
            System.out.println("Ad: " + ad);
            System.out.println("Yaş: " + yas);
            System.out.println("Not: " + not);
        }
    }
}
