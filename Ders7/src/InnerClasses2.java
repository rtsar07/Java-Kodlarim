public class InnerClasses2 {

    public class BankaSistemi {

        private static int genelIslemSayaci;
        private static double bankaGenelKasasi;

        public static class ParaTransferiModulu {

            public static class TransferTalebi {

                private String gonderenH;
                private String aliciH;
                private double miktar;
                private String aciklama;

                public TransferTalebi(String gonderenH, String aliciH, double miktar, String aciklama) {
                    this.gonderenH = gonderenH;
                    this.aliciH = aliciH;
                    this.miktar = miktar;
                    this.aciklama = aciklama;
                }

                public void IslemiGerceklestir() {
                    genelIslemSayaci++;
                    System.out.println("Transfer İşlemi : ");
                    System.out.println(gonderenH);
                    System.out.println(aliciH);
                    System.out.println(miktar);
                    System.out.println(aciklama);

                    bankaGenelKasasi += miktar;
                    System.out.println("Banka genel kasası güncel bakiye : " + bankaGenelKasasi);
                }
            }
        }

        public static class KrediAnalizi {

            public static class MusteriVerisi {

                private String adSoyad;
                private int krediSkoru;
                private double aylikGelir;
                private double mevcutBorc;

                public MusteriVerisi(String adSoyad, int krediSkoru, double aylikGelir, double mevcutBorc) {
                    this.adSoyad = adSoyad;
                    this.krediSkoru = krediSkoru;
                    this.aylikGelir = aylikGelir;
                    this.mevcutBorc = mevcutBorc;
                }

                public void riskAnalizi() {
                    genelIslemSayaci++;

                    double borcOrani = mevcutBorc / aylikGelir;

                    System.out.println("Kredi risk analizi : ");
                    System.out.println(adSoyad);
                    System.out.println(krediSkoru);
                    System.out.println("Borc Orani: " + borcOrani);

                    if (krediSkoru > 700 && borcOrani < 0.3) {
                        System.out.println("KREDİ ONAYLANDI ");
                    } else {
                        System.out.println("KREDİ REDDEDİLDİ ");
                    }
                }
            }
        }

        public static int getGenelIslemSayaci() {
            return genelIslemSayaci;
        }
    }

    public static void main(String[] args) {

        // Transfer oluşturma
        BankaSistemi.ParaTransferiModulu.TransferTalebi transfer =
                new BankaSistemi.ParaTransferiModulu.TransferTalebi(
                        "TR12 1234 5678 9123",
                        "TR90 1234 5678 9123",
                        15000,
                        "Kira"
                );

        transfer.IslemiGerceklestir();

        // Kredi analizi
        BankaSistemi.KrediAnalizi.MusteriVerisi musteri =
                new BankaSistemi.KrediAnalizi.MusteriVerisi(
                        "Ali Veli",
                        720,
                        25000,
                        3000
                );

        musteri.riskAnalizi();

        // Genel işlem sayacı
        System.out.println("Toplam İşlem :  " + BankaSistemi.getGenelIslemSayaci());
    }
}