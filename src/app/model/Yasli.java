package app.model;

public class Yasli extends Yolcu {
    public Yasli(String ad) {
        super(ad);
    }

    @Override
    public double ucretHesapla(Arac arac) {
        return arac.getUcret() * 0.3; // %70 indirim
    }
}
