public class InnerClasses {

    // STATIC OLMAYAN IC SINIF ORNEĞİ


    public static class EmlakYonetimSistemi{
        private String sirketAdi = "Güven Emlak"  ;
        private String il = "TRABZON" ;

        public class Emlak{//iç class
            private String emlakTuru;
            private double kiraBedeli;
            private String adres ;
            public Emlak(String emlakTuru, double kiraBedeli, String adres){
                //iç class constructor
                this.emlakTuru = emlakTuru;
                this.kiraBedeli = kiraBedeli;
                this.adres = adres;

            }
            public void emlakBilgisiGoster(){
                System.out.println("Emlak Bilgisi : ");
                System.out.println(sirketAdi);// ana classtaki değişken
                System.out.println(il);//iç classta direkt ulaştık
                System.out.println(emlakTuru);
                System.out.println(kiraBedeli);
                System.out.println(adres);
            }

            public class Kiraci{// iç clasın içinde iç class
                private String adSoyad;
                private String tc ;
                private int kiraSuresi;

                public Kiraci(String adSoyad, String tc, int kiraSuresi){
                    this.adSoyad = adSoyad;
                    this.tc = tc;
                    this.kiraSuresi = kiraSuresi;
                }
                public void kiraSozlesmesiYazdir(){
                    System.out.println("Kira Sözleşmesi : ");
                    System.out.println(adSoyad + " "  +tc);
                    System.out.println(emlakTuru);
                    System.out.println(kiraBedeli);
                    System.out.println(kiraSuresi);
                    System.out.println("Tutar : " +  kiraSuresi*kiraBedeli);

                }
            }
        }


    }
    public static void main(String[] args) {
        // innerclass(iç sınıf)
        // iç içe sınıflar

        // ana sınıf tanımlama
        EmlakYonetimSistemi sistem =  new EmlakYonetimSistemi();
        //iç sınıf tanımlama
        EmlakYonetimSistemi.Emlak ev = sistem.new Emlak("3+1 Daire" , 18000,"Yalıncak");
        ev.emlakBilgisiGoster();

        System.out.println("<-------------------------------------->");

        // en içteki class tanımlaması
        EmlakYonetimSistemi.Emlak.Kiraci kiraci=
                ev.new Kiraci("Ali Veli","123456789" ,12);
        kiraci.kiraSozlesmesiYazdir();


    }
}
