package app.model;

public class Edge {
    private String kaynak;
    private String hedef;
    private Arac arac;

    public Edge(String kaynak, String hedef, Arac arac) {
        this.kaynak = kaynak;
        this.hedef = hedef;
        this.arac = arac;
    }

    public String getKaynak() {
        return kaynak;
    }

    public String getHedef() {
        return hedef;
    }

    public Arac getArac() {
        return arac;
    }

    public double getMesafe() {
        return arac.getMesafe();
    }

    public double getSure() {
        return arac.getSure();
    }

    // 🔧 Burayı değiştirdik — ücret hesaplamasını aracın kendi fonksiyonuyla yapıyoruz
    public double getUcret() {
        return arac.ucretHesapla();
    }

    public String getTip() {
        return arac.getTip();
    }
}
