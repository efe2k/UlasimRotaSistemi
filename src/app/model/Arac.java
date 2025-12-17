package app.model;

public abstract class Arac {
    protected String tip;
    protected double ucret;
    protected double mesafe;
    protected double sure;

    public Arac(String tip, double ucret, double mesafe, double sure) {
        this.tip = tip;
        this.ucret = ucret;
        this.mesafe = mesafe;
        this.sure = sure;
    }


    public String getTip() {
        return tip;
    }

    public double getUcret() {
        return ucret;
    }

    public double getMesafe() {
        return mesafe;
    }

    public double getSure() {
        return sure;
    }
    @Override
    public String toString() {
        return getTip() + " | " + mesafe + " km, " + sure + " dk, " + ucretHesapla() + " TL";
    }


    // Soyut metot: Her araç tipi kendi ücret hesaplama algoritmasını uygulayabilir
    public abstract double ucretHesapla();
}
