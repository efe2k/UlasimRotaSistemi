package app.model;

public class Durak {
    private String ad;
    private double enlem;
    private double boylam;
    private String tip; // "bus", "tram", vs.

    public Durak(String ad, double enlem, double boylam, String tip) {
        this.ad = ad;
        this.enlem = enlem;
        this.boylam = boylam;
        this.tip = tip;
    }

    public String getAd() {
        return ad;
    }

    public double getEnlem() {
        return enlem;
    }

    public double getBoylam() {
        return boylam;
    }

    public String getTip() {
        return tip;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public void setEnlem(double enlem) {
        this.enlem = enlem;
    }

    public void setBoylam(double boylam) {
        this.boylam = boylam;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }


}
