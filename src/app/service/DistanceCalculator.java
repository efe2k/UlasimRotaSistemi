package app.service;

import app.model.*;
import java.util.List;
import java.util.ArrayList;


public class DistanceCalculator {

    public static final double TAKSI_ACILIS = 10.0;
    public static final double TAKSI_KM_UCRETI = 4.0;


    // Diğer metodlar burada

    public static List<Edge> getKenarlarYol(Graph graph, List<String> yol) {
        List<Edge> kenarlar = new ArrayList<>();
        for (int i = 0; i < yol.size() - 1; i++) {
            String kaynaktan = yol.get(i);
            String hedefe = yol.get(i + 1);

            for (Edge edge : graph.getKenarlar()) {
                if (edge.getKaynak().equals(kaynaktan) && edge.getHedef().equals(hedefe)) {
                    kenarlar.add(edge);
                    break;
                }
            }
        }
        return kenarlar;
    }

    public static double toplamMesafe(List<Edge> kenarlar) {
        double toplam = 0;
        for (Edge edge : kenarlar) {
            toplam += edge.getMesafe();
        }
        return toplam;
    }

    public static double toplamSure(List<Edge> edges) {
        double toplam = 0.0;

        for (Edge edge : edges) {
            if (edge.getTip().equals("walk")) {
                // Ortalama yürüyüş hızı: 4.8 km/h ≈ 0.08 km/dk
                toplam += edge.getMesafe() / 0.08;
            } else {
                toplam += edge.getSure();
            }
        }

        return toplam;
    }



    public static double toplamUcret(List<Edge> kenarlar, Yolcu yolcu) {
        double toplam = 0.0;
        for (Edge kenar : kenarlar) {
            toplam += yolcu.ucretHesapla(kenar.getArac());
        }
        return toplam;
    }



}
