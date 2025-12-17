package app.service;

import app.model.*;
import app.util.KonumHelper;

import java.util.List;

public class UlasimAlternatifleriService {

    public static String alternatifleriHesapla(Graph graph, List<Durak> duraklar,
                                               String baslangicAd, String hedefAd, Yolcu yolcu) {

        StringBuilder sb = new StringBuilder();

        // 🛑 Hatalı giriş kontrolü
        if (baslangicAd == null || baslangicAd.isBlank() || hedefAd == null || hedefAd.isBlank()) {
            return "⚠️ Başlangıç veya hedef durak adı boş! Lütfen geçerli değerler giriniz.\n";
        }

        // 🔍 Durakları bul
        Durak baslangic = null;
        Durak hedef = null;

        for (Durak d : duraklar) {
            if (d.getAd().equalsIgnoreCase(baslangicAd)) {
                baslangic = d;
            }
            if (d.getAd().equalsIgnoreCase(hedefAd)) {
                hedef = d;
            }
        }

        // ❌ Duraklar bulunamazsa
        if (baslangic == null || hedef == null) {
            return "❌ Geçerli durak adları girilmedi. Lütfen verisetindeki durak adlarını kullanın.\n";
        }

        // ✅ 1. Taksi ile doğrudan
        double mesafeKm = KonumHelper.haversine(baslangic.getEnlem(), baslangic.getBoylam(),
                hedef.getEnlem(), hedef.getBoylam());
        double sureDakika = mesafeKm / 0.6;
        double taksiUcret = yolcu.ucretHesapla(new Taksi(mesafeKm, sureDakika, 10, 4));

        sb.append("🚖 Taksi ile doğrudan git:\n");
        sb.append("Mesafe: ").append(String.format("%.2f", mesafeKm)).append(" km\n");
        sb.append("Süre: ").append((int) sureDakika).append(" dk\n");
        sb.append("Ücret: ").append(String.format("%.2f", taksiUcret)).append(" TL\n\n");

        // ✅ 2. Yürüyerek doğrudan
        double yuruSure = mesafeKm / 0.08;

        sb.append("👟 Yürüyerek doğrudan git:\n");
        sb.append("Mesafe: ").append(String.format("%.2f", mesafeKm)).append(" km\n");
        sb.append("Süre: ").append((int) yuruSure).append(" dk\n\n");

        // ✅ 3. Toplu taşıma ile rota
        List<String> rota = ShortestPathService.enKisaYol(graph, baslangic.getAd(), hedef.getAd());

        if (rota != null && !rota.isEmpty()) {
            List<Edge> kenarlar = DistanceCalculator.getKenarlarYol(graph, rota);
            double topluMesafe = DistanceCalculator.toplamMesafe(kenarlar);
            double topluSure = DistanceCalculator.toplamSure(kenarlar);
            double topluUcret = DistanceCalculator.toplamUcret(kenarlar, yolcu);

            sb.append("🚌 Toplu Taşıma ile Git:\n");
            sb.append("Mesafe: ").append(String.format("%.2f", topluMesafe)).append(" km\n");
            sb.append("Süre: ").append((int) topluSure).append(" dk\n");
            sb.append("Ücret: ").append(String.format("%.2f", topluUcret)).append(" TL\n");
        } else {
            sb.append("❌ Toplu taşıma ile rota bulunamadı.\n");
        }

        return sb.toString();
    }
}
