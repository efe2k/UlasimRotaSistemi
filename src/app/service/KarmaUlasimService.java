package app.service;

import app.model.*;
import app.util.KonumHelper;

import java.util.*;
import java.util.stream.Collectors;

public class KarmaUlasimService {

    public static String hesaplaKarmaYol(Graph graph, List<Durak> duraklar,
                                         double baslatLat, double baslatLon,
                                         double hedefLat, double hedefLon,
                                         Yolcu yolcu) {

        StringBuilder sb = new StringBuilder();

        // En yakın durakları al
        List<Durak> yakinBaslangiclar = KonumHelper.enYakinNDurak(duraklar, baslatLat, baslatLon, 3);
        List<Durak> yakinHedefler = KonumHelper.enYakinNDurak(duraklar, hedefLat, hedefLon, 3);

        Durak secilenBaslangic = yakinBaslangiclar.get(0);
        Durak secilenHedef = yakinHedefler.get(0);

        sb.append("📍 En Yakın Duraklar:\n");
        sb.append("Başlangıç Konumuna En Yakın Durak: ").append(secilenBaslangic.getAd()).append("\n");
        sb.append("Hedef Konuma En Yakın Durak: ").append(secilenHedef.getAd()).append("\n\n");

        // 🚖 Taksi ile Direkt
        double taksiMesafe = KonumHelper.haversine(baslatLat, baslatLon, hedefLat, hedefLon);
        double taksiSure = taksiMesafe / 0.6;
        double taksiUcret = yolcu.ucretHesapla(new Taksi(taksiMesafe, taksiSure, 10, 4));

        sb.append("🚖 Taksi ile Direkt:\n");
        sb.append(String.format("Mesafe: %.2f km | Süre: %d dk | Ücret: %.2f TL\n\n",
                taksiMesafe, (int) taksiSure, taksiUcret));

        // 👟 Sadece Yürüyüş
        double yurumeSure = taksiMesafe / 0.08;
        sb.append("👟 Sadece Yürüyüş:\n");
        sb.append(String.format("Mesafe: %.2f km | Süre: %d dk\n\n", taksiMesafe, (int) yurumeSure));

        // 🚶 + 🚌 + 🚶 Yürü + Toplu + Yürü
        boolean yolBulundu = false;
        for (Durak baslangicDurak : yakinBaslangiclar) {
            for (Durak hedefDurak : yakinHedefler) {
                List<String> rota = ShortestPathService.enKisaYol(graph, baslangicDurak.getAd(), hedefDurak.getAd());
                if (rota != null && !rota.isEmpty()) {
                    List<Edge> kenarlar = DistanceCalculator.getKenarlarYol(graph, rota);
                    double topluMesafe = DistanceCalculator.toplamMesafe(kenarlar);
                    double topluSure = DistanceCalculator.toplamSure(kenarlar);
                    double topluUcret = DistanceCalculator.toplamUcret(kenarlar, yolcu);

                    double yuru1 = KonumHelper.haversine(baslatLat, baslatLon, baslangicDurak.getEnlem(), baslangicDurak.getBoylam());
                    double yuru2 = KonumHelper.haversine(hedefLat, hedefLon, hedefDurak.getEnlem(), hedefDurak.getBoylam());

                    double yuruSure1 = yuru1 / 0.08;
                    double yuruSure2 = yuru2 / 0.08;

                    sb.append("🚶 + 🚌 + 🚶 Karma Rota (Yürü + Toplu Taşıma + Yürü):\n");
                    sb.append(String.format("Toplam Mesafe: %.2f km\n", yuru1 + topluMesafe + yuru2));
                    sb.append(String.format("Toplam Süre: %d dk\n", (int) (yuruSure1 + topluSure + yuruSure2)));
                    sb.append(String.format("Toplam Ücret: %.2f TL\n\n", topluUcret));
                    yolBulundu = true;
                    break;
                }
            }
            if (yolBulundu) break;
        }

        if (!yolBulundu) {
            sb.append("❌ Toplu taşıma ile uygun yol bulunamadı.\n\n");
        }

        // 🚖 + 🚌 Taksi + Toplu Taşıma
        for (Durak baslangicDurak : yakinBaslangiclar) {
            for (Durak hedefDurak : yakinHedefler) {
                List<String> rota = ShortestPathService.enKisaYol(graph, baslangicDurak.getAd(), hedefDurak.getAd());
                if (rota != null && !rota.isEmpty()) {
                    double taksiIlkMesafe = KonumHelper.haversine(baslatLat, baslatLon, baslangicDurak.getEnlem(), baslangicDurak.getBoylam());
                    double taksiIlkSure = taksiIlkMesafe / 0.6;
                    double taksiIlkUcret = yolcu.ucretHesapla(new Taksi(taksiIlkMesafe, taksiIlkSure, 10, 4));

                    List<Edge> kenarlar = DistanceCalculator.getKenarlarYol(graph, rota);
                    double topluMesafe = DistanceCalculator.toplamMesafe(kenarlar);
                    double topluSure = DistanceCalculator.toplamSure(kenarlar);
                    double topluUcret = DistanceCalculator.toplamUcret(kenarlar, yolcu);

                    sb.append("🚖 + 🚌 Taksi + Toplu Taşıma:\n");
                    sb.append(String.format("Toplam Mesafe: %.2f km\n", taksiIlkMesafe + topluMesafe));
                    sb.append(String.format("Toplam Süre: %d dk\n", (int) (taksiIlkSure + topluSure)));
                    sb.append(String.format("Toplam Ücret: %.2f TL\n\n", taksiIlkUcret + topluUcret));
                    break;
                }
            }
        }

        // 🚖 + 🚶 Taksi + Yürüme
        double taksiSonMesafe = KonumHelper.haversine(baslatLat, baslatLon, secilenBaslangic.getEnlem(), secilenBaslangic.getBoylam());
        double yuruSonMesafe = KonumHelper.haversine(secilenBaslangic.getEnlem(), secilenBaslangic.getBoylam(), hedefLat, hedefLon);

        double taksiSonSure = taksiSonMesafe / 0.6;
        double yuruSonSure = yuruSonMesafe / 0.08;

        double taksiSonUcret = yolcu.ucretHesapla(new Taksi(taksiSonMesafe, taksiSonSure, 10, 4));

        sb.append("🚖 + 🚶 Taksi + Yürüme:\n");
        sb.append(String.format("Toplam Mesafe: %.2f km\n", taksiSonMesafe + yuruSonMesafe));
        sb.append(String.format("Toplam Süre: %d dk\n", (int) (taksiSonSure + yuruSonSure)));
        sb.append(String.format("Toplam Ücret: %.2f TL\n", taksiSonUcret));

        return sb.toString();
    }
}
