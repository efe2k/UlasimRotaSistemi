package app.model;

public class Ogrenci extends Yolcu {
    public Ogrenci(String ad) {
        super(ad);
    }

    @Override
    public double ucretHesapla(Arac arac) {
        return arac.getUcret() * 0.5; // %50 indirim
    }
}
