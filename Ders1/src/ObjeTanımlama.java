public class ObjeTanımlama {
    public static void main(String[] args) {
        Kitap kitap1 = new Kitap("Suç ve Ceza", "Fyodor Dostoyevski", 687);
        kitap1.bilgileriGoster();

    }

    public static class Kitap {
        String adi;
        String yazar;
        int ssayisi;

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