public class Inheritance5 {

    static class Medya {
        String baslik;
        int yayinYili;

        Medya(String baslik, int yayinYili) {
            this.baslik = baslik;
            this.yayinYili = yayinYili;
        }

        void oynat() {
            System.out.println("Medya oynatılıyor");
        }

        void bilgiGoster() {
            System.out.println("Başlık : " + baslik + " , Yayın Yılı : " + yayinYili);
        }
    }

    static class Film extends Medya {
        String yonetmen;

        Film(String baslik, int yayinYili, String yonetmen) {
            super(baslik, yayinYili);
            this.yonetmen = yonetmen;
        }

        @Override
        void oynat() {
            System.out.println("Film oynatılıyor : " + baslik + " , Yönetmen : " + yonetmen);
        }

        @Override
        void bilgiGoster() {
            super.bilgiGoster();
            System.out.println("Tür : Film");
        }
    }

    static class Podcast extends Medya {
        String konuk;

        Podcast(String baslik, int yayinYili, String konuk) {
            super(baslik, yayinYili);
            this.konuk = konuk;
        }

        @Override
        void oynat() {
            System.out.println("Podcast oynatılıyor : " + baslik + " , Konuk : " + konuk);
        }

        @Override
        void bilgiGoster() {
            super.bilgiGoster();
            System.out.println("Tür : Podcast");
        }
    }

    public static void main(String[] args) {
        Medya[] medyaListesi = {
                new Film("Film1", 2021, "Ali Veli"),
                new Podcast("Teknoloji Sohbetleri", 2025, "Selçuk Bayraktar")
        };

        for (Medya medya : medyaListesi) {
            medya.bilgiGoster();
            medya.oynat();
            System.out.println("----------------------");
        }
    }
}