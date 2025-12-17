package app.service;

import app.model.Edge;
import app.model.Graph;
import app.model.Durak;


import java.util.*;

public class ShortestPathService {

    public static List<String> enKisaYol(Graph graph, String baslangic, String hedef) {
        Map<String, Double> mesafe = new HashMap<>();
        Map<String, String> onceki = new HashMap<>();
        PriorityQueue<String> queue = new PriorityQueue<>(Comparator.comparingDouble(mesafe::get));

        for (Durak durak : graph.getDuraklar()) {
            mesafe.put(durak.getAd(), Double.POSITIVE_INFINITY);
        }


        mesafe.put(baslangic, 0.0);
        queue.add(baslangic);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            if (current.equals(hedef)) break;

            for (Edge edge : graph.getKomsular(current)) {
                if (edge.getTip().equals("walk")) continue; // yürüyüş kenarlarını hariç tut

                String komsu = edge.getHedef();
                double yeniMesafe = mesafe.get(current) + edge.getMesafe();

                if (yeniMesafe < mesafe.get(komsu)) {
                    mesafe.put(komsu, yeniMesafe);
                    onceki.put(komsu, current);
                    queue.add(komsu);
                }
            }
        }

        // Yol oluşturalım
        List<String> yol = new ArrayList<>();
        String adim = hedef;
        while (adim != null) {
            yol.add(0, adim);
            adim = onceki.get(adim);
        }

        if (yol.size() == 1 && !yol.get(0).equals(baslangic)) {
            return null; // yol yok
        }

        return yol;
    }

    private static class Node {
        String name;
        double cost;
        Node(String name, double cost) {
            this.name = name;
            this.cost = cost;
        }
    }

    private static List<String> buildPath(Map<String, String> oncekiDurak, String baslangic, String hedef) {
        LinkedList<String> yol = new LinkedList<>();
        String current = hedef;
        while (current != null) {
            yol.addFirst(current);
            current = oncekiDurak.get(current);
        }
        return yol.getFirst().equals(baslangic) ? yol : Collections.emptyList();
    }

    public static List<String> enHizliRota(Graph graph, String baslangic, String hedef) {
        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingDouble(n -> n.cost));
        Map<String, Double> sureMap = new HashMap<>();
        Map<String, String> oncekiDurak = new HashMap<>();

        for (Durak d : graph.getDuraklar()) {
            sureMap.put(d.getAd(), Double.POSITIVE_INFINITY);
        }
        sureMap.put(baslangic, 0.0);

        queue.add(new Node(baslangic, 0.0));

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            if (current.name.equals(hedef)) break;

            for (Edge edge : graph.getKenarlar()) {
                if (edge.getKaynak().equals(current.name)) {
                    System.out.println("🚀 enHizliRota için işlenen kenar: " + edge.getKaynak() + " -> " + edge.getHedef() + " (" + edge.getTip() + ")");

                    double yeniSure = current.cost + edge.getSure();
                    if (yeniSure < sureMap.get(edge.getHedef())) {
                        sureMap.put(edge.getHedef(), yeniSure);
                        oncekiDurak.put(edge.getHedef(), current.name);
                        queue.add(new Node(edge.getHedef(), yeniSure));
                    }
                }
            }
        }

        return buildPath(oncekiDurak, baslangic, hedef);
    }

    public static List<String> enHizliYol(Graph graph, String baslangic, String hedef) {
        Map<String, Double> sureler = new HashMap<>();
        Map<String, String> onceki = new HashMap<>();
        PriorityQueue<String> queue = new PriorityQueue<>(Comparator.comparingDouble(sureler::get));

        for (Durak durak : graph.getDuraklar()) {
            sureler.put(durak.getAd(), Double.POSITIVE_INFINITY);
        }

        sureler.put(baslangic, 0.0);
        queue.add(baslangic);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(hedef)) break;

            for (Edge edge : graph.getKomsular(current)) {
                if (edge.getTip().equals("walk")) continue; // 👈 yürüyüşü dahil etme!

                String komsu = edge.getHedef();
                double yeniSure = sureler.get(current) + edge.getSure();

                if (yeniSure < sureler.get(komsu)) {
                    sureler.put(komsu, yeniSure);
                    onceki.put(komsu, current);
                    queue.add(komsu);
                }
            }
        }

        // Geriye doğru yolu oluştur
        List<String> yol = new ArrayList<>();
        String current = hedef;
        while (current != null) {
            yol.add(0, current);
            current = onceki.get(current);
        }

        if (yol.size() == 1 && !yol.get(0).equals(baslangic)) {
            return new ArrayList<>(); // Uygun yol bulunamadı
        }

        return yol;
    }



    public static List<String> enUcuzYol(Graph graph, String baslangic, String hedef) {
        Map<String, Double> ucretler = new HashMap<>();
        Map<String, String> onceki = new HashMap<>();
        PriorityQueue<String> queue = new PriorityQueue<>(Comparator.comparingDouble(ucretler::get));

        for (Durak durak : graph.getDuraklar()) {
            ucretler.put(durak.getAd(), Double.POSITIVE_INFINITY);
        }

        ucretler.put(baslangic, 0.0);
        queue.add(baslangic);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(hedef)) break;

            for (Edge edge : graph.getKomsular(current)) {
                // Sadece otobüs veya tramvay gibi ulaşım tiplerini kullan
                if (edge.getTip().equals("walk")) continue;

                String komsu = edge.getHedef();
                double yeniUcret = ucretler.get(current) + edge.getUcret();

                if (yeniUcret < ucretler.get(komsu)) {
                    ucretler.put(komsu, yeniUcret);
                    onceki.put(komsu, current);
                    queue.add(komsu);
                }
            }
        }

        // Geriye doğru yolu oluştur
        List<String> yol = new ArrayList<>();
        String current = hedef;
        while (current != null) {
            yol.add(0, current);
            current = onceki.get(current);
        }

        if (yol.size() == 1 && !yol.get(0).equals(baslangic)) {
            return new ArrayList<>(); // Uygun yol bulunamadı
        }

        return yol;
    }




    public static List<String> enUcuzRota(Graph graph, String baslangic, String hedef) {
        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingDouble(n -> n.cost));
        Map<String, Double> maliyetMap = new HashMap<>();
        Map<String, String> oncekiDurak = new HashMap<>();

        for (Durak d : graph.getDuraklar()) {
            maliyetMap.put(d.getAd(), Double.POSITIVE_INFINITY);
        }
        maliyetMap.put(baslangic, 0.0);

        queue.add(new Node(baslangic, 0.0));

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            if (current.name.equals(hedef)) break;

            for (Edge edge : graph.getKenarlar()) {
                if (edge.getTip().equals("walk")) continue; // yürüyüşü dahil etme
                if (edge.getKaynak().equals(current.name)) {
                    System.out.println("💰 enUcuzRota için işlenen kenar: " + edge.getKaynak() + " -> " + edge.getHedef() + " (" + edge.getTip() + ")");

                    double yeniMaliyet = current.cost + edge.getUcret();
                    if (yeniMaliyet < maliyetMap.get(edge.getHedef())) {
                        maliyetMap.put(edge.getHedef(), yeniMaliyet);
                        oncekiDurak.put(edge.getHedef(), current.name);
                        queue.add(new Node(edge.getHedef(), yeniMaliyet));
                    }
                }
            }
        }

        return buildPath(oncekiDurak, baslangic, hedef);
    }

    public static List<String> yuruyusRota(Graph graph, String baslangic, String hedef) {
        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingDouble(n -> n.cost));
        Map<String, Double> mesafeMap = new HashMap<>();
        Map<String, String> oncekiDurak = new HashMap<>();

        for (Durak d : graph.getDuraklar()) {
            mesafeMap.put(d.getAd(), Double.POSITIVE_INFINITY);
        }
        mesafeMap.put(baslangic, 0.0);
        queue.add(new Node(baslangic, 0.0));

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            if (current.name.equals(hedef)) break;

            for (Edge edge : graph.getKenarlar()) {
                if (!edge.getTip().equals("walk")) continue; // sadece yürüyüş izinli
                if (edge.getKaynak().equals(current.name)) {
                    double yeniMesafe = current.cost + edge.getMesafe();
                    if (yeniMesafe < mesafeMap.get(edge.getHedef())) {
                        mesafeMap.put(edge.getHedef(), yeniMesafe);
                        oncekiDurak.put(edge.getHedef(), current.name);
                        queue.add(new Node(edge.getHedef(), yeniMesafe));
                    }
                }
            }
        }

        return buildPath(oncekiDurak, baslangic, hedef);
    }


}
