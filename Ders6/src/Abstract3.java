import java.util.*;


public class Abstract3 {

    static abstract class SensorOlayDinleyici{
        public abstract void veriOlustu(String sensorAdi , double deger);
        public abstract void hataOlustu(String sensorAdi , String mesaj);

    }
    static abstract class Sensor{
        protected String ad ;
        protected boolean aktif ;
        protected List<SensorOlayDinleyici> dinleyiciler = new ArrayList<>();
        public Sensor(String ad){
            this.ad = ad;
        }
        protected abstract double veriOku();
        protected abstract boolean veriGecerliMi(double veri);
        public final void okuVeIsle(){
            if(!aktif){
                bildirimHata("Sensor aktif değil");
                return;
            }
            try{
                double veri = veriOku();
                if(veriGecerliMi(veri)){
                    bildirimVeri(veri);
                }else{
                    bildirimHata("Gecersiz veri algılandı");
                }
            }catch (Exception e){
                bildirimHata("Okuma hatası : " + e.getMessage());
            }
        }
        public void dinleyiciEkle(SensorOlayDinleyici d){
            dinleyiciler.add(d);
        }
        protected void bildirimVeri(double veri){
            for(SensorOlayDinleyici d : dinleyiciler){
                d.veriOlustu(ad,veri);
            }
        }
        protected void bildirimHata(String mesaj){
            for(SensorOlayDinleyici d : dinleyiciler){
                d.hataOlustu(ad,mesaj);
            }
        }
    }
    static class SicaklikSensoru extends Sensor{
        private Random rand = new Random();
        public SicaklikSensoru(){
            super("Sıcaklık Sensörü");
        }
        @Override
        protected double veriOku() {
            return rand.nextDouble()*80-20;
        }

        @Override
        protected boolean veriGecerliMi(double veri) {
            return veri>= -30 && veri <= 70;
        }
    }
    static class NemSensoru extends Sensor{
        private Random rand = new Random();
        public NemSensoru(){
            super("Nem Sensörü");

        }

        @Override
        protected double veriOku() {
            return rand.nextDouble()*110;
        }

        @Override
        protected boolean veriGecerliMi(double veri) {
            return veri>= 0 && veri <= 100;
        }
    }
    public static void main(String[] args) {
        Sensor sicaklik = new SicaklikSensoru();
        Sensor nem = new NemSensoru();

        SensorOlayDinleyici dinleyici = new SensorOlayDinleyici() {
            @Override
            public void veriOlustu(String sensorAdi, double deger) {
                System.out.println(sensorAdi + " -> Veri : " + deger);
            }

            @Override
            public void hataOlustu(String sensorAdi, String mesaj) {
                System.out.println(sensorAdi + " -> [HATA] : " + mesaj);

            }
        };
        sicaklik.dinleyiciEkle(dinleyici);
        nem.dinleyiciEkle(dinleyici);

        for(int i = 0;i<5;i++){
            sicaklik.okuVeIsle();
            nem.okuVeIsle();
            System.out.println("----------------------------------------------------------");

        }
    }
}