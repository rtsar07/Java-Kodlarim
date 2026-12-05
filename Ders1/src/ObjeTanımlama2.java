public class ObjeTanımlama2 {
    public static void main(String[] args) {
        Kitap k1 = new Kitap();
        k1.adi = "Suc ve Ceza" ;
        k1.yazar = "Dostoyevski" ;
        k1.ssayisi = 687;
        k1.bilgileriGoster();

    }

    public static class Kitap {
        String adi;
        String yazar;
        int ssayisi;



        public void bilgileriGoster() {
            System.out.println("Kitap adi : " + adi);
            System.out.println("Kitap yazari : " + yazar);
            System.out.println("Kitap sayfa sayisi: " + ssayisi);
        }
    }
}