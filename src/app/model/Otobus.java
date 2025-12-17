package app.model;

public class Otobus extends Arac {

    public Otobus(double ucret, double mesafe, int sure) {
        super("bus", ucret, mesafe, sure);
    }

    @Override
    public double ucretHesapla() {
        return this.ucret; // sabit ücret
    }
}
