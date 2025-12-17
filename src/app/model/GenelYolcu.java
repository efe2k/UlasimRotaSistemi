package app.model;

public class GenelYolcu extends Yolcu {
    public GenelYolcu(String ad) {
        super(ad);
    }

    @Override
    public double ucretHesapla(Arac arac) {
        return arac.getUcret(); // tam ücret
    }
}
