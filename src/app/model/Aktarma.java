package app.model;

public class Aktarma {
    private String kaynakDurak;  // örneğin: "tram_sekapark"
    private String hedefDurak;   // örneğin: "bus_sekapark"
    private double sure;         // dakika cinsinden
    private double ucret;        // TL cinsinden

    public Aktarma(String kaynakDurak, String hedefDurak, double sure, double ucret) {
        this.kaynakDurak = kaynakDurak;
        this.hedefDurak = hedefDurak;
        this.sure = sure;
        this.ucret = ucret;
    }

    public String getKaynakDurak() {
        return kaynakDurak;
    }

    public void setKaynakDurak(String kaynakDurak) {
        this.kaynakDurak = kaynakDurak;
    }

    public String getHedefDurak() {
        return hedefDurak;
    }

    public void setHedefDurak(String hedefDurak) {
        this.hedefDurak = hedefDurak;
    }

    public double getSure() {
        return sure;
    }

    public void setSure(double sure) {
        this.sure = sure;
    }

    public double getUcret() {
        return ucret;
    }

    public void setUcret(double ucret) {
        this.ucret = ucret;
    }
}
