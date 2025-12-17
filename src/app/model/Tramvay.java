package app.model;

public class Tramvay extends Arac {

    public Tramvay(double ucret, double mesafe, int sure) {
        super("tram", ucret, mesafe, sure);
    }

    @Override
    public double ucretHesapla() {
        return this.ucret; // sabit ücret
    }
}
