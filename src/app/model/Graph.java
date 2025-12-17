package app.model;

import java.util.List;
import java.util.ArrayList;


public class Graph {

    private List<Durak> duraklar;
    private List<Edge> kenarlar;
    private List<Aktarma> aktarmalar;

    public Graph(List<Durak> duraklar, List<Edge> kenarlar, List<Aktarma> aktarmalar) {
        this.duraklar = duraklar;
        this.kenarlar = kenarlar;
        this.aktarmalar = aktarmalar;
    }

    // getter'lar (ileride kullanacaksak)
    public List<Durak> getDuraklar() {
        return duraklar;
    }

    public List<Edge> getKenarlar() {
        return kenarlar;
    }

    public List<Aktarma> getAktarmalar() {
        return aktarmalar;
    }
    public List<Edge> getKomsular(String durakAdi) {
        List<Edge> komsular = new ArrayList<>();
        for (Edge edge : kenarlar) {
            if (edge.getKaynak().equals(durakAdi)) {
                komsular.add(edge);
            }
        }
        return komsular;
    }

    public Durak getDurak(String id) {
        for (Durak d : duraklar) {
            if (d.getAd().equals(id)) {
                return d;
            }
        }
        return null;
    }




}
