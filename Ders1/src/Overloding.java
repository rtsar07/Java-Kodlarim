public class Overloding {
    public static void main(String[] args) {
        Kitap kitap1 = new Kitap("Suç ve Ceza", "Fyodor Dostoyevski", 687);
        kitap1.bilgileriGoster();

        System.out.println("--------------------");

        Kitap k2 = new Kitap("AAA") ;
        k2.bilgileriGoster();

    }

    public static class Kitap {
        String adi;
        String yazar;
        int ssayisi;

        public Kitap() {

        }
        public Kitap(String adi){
            this.adi = adi;
        }
        public Kitap(String adi , String yazar){
            this.adi = adi;
            this.yazar = yazar;
        }

        public Kitap(String adi, String yazar, int ssayisi) {
            this.adi = adi;
            this.yazar = yazar;
            this.ssayisi = ssayisi;
        }

        public void bilgileriGoster() {
            System.out.println("Kitap adi : " + adi);
            System.out.println("Kitap yazari : " + yazar);
            System.out.println("Kitap sayfa sayisi: " + ssayisi);
        }
    }
}