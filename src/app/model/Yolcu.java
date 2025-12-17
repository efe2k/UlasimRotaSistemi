package app.model;

public abstract class Yolcu {
    private String ad;

    public Yolcu(String ad) {
        this.ad = ad;
    }

    public String getAd() {
        return ad;
    }

    public abstract double ucretHesapla(Arac arac);  // ← buraya dikkat
}
