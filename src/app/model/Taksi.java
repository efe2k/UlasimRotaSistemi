package app.model;

public class Taksi extends Arac {

    private double acilisUcreti;
    private double kmBasiUcret;

    public Taksi(double mesafe, double sure, double acilisUcreti, double kmBasiUcret) {
        super("taksi", 0.0, mesafe, sure);
        this.acilisUcreti = acilisUcreti;
        this.kmBasiUcret = kmBasiUcret;
        this.ucret = ucretHesapla(); // Hesapla ve set et
    }


    @Override
    public double ucretHesapla() {
        return acilisUcreti + mesafe * kmBasiUcret;
    }
}
