package app.util;
import app.model.Durak;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;




public class KonumHelper {

    // Haversine formülü: iki koordinat arasındaki mesafeyi hesaplar
    public static double haversine(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Dünya yarıçapı (km)
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c; // mesafe (km)
    }

    public static Durak enYakinDurak(List<Durak> duraklar, double lat, double lon) {
        Durak enYakin = null;
        double minMesafe = Double.POSITIVE_INFINITY;

        for (Durak durak : duraklar) {
            double mesafe = KonumHelper.haversine(lat, lon, durak.getEnlem(), durak.getBoylam());
            if (mesafe < minMesafe) {
                minMesafe = mesafe;
                enYakin = durak;
            }
        }

        return enYakin;
    }
    public static double tahminiYurumeSuresi(double mesafeKm) {
        return mesafeKm / 0.08; // 4.8 km/h ≈ 0.08 km/dk
    }

    public static double tahminiTaksiUcreti(double mesafeKm) {
        return 10.0 + mesafeKm * 4.0; // Açılış ücreti + km başı
    }

    public static List<Durak> enYakinNDurak(List<Durak> duraklar, double lat, double lon, int N) {
        return duraklar.stream()
                .sorted(Comparator.comparingDouble(d -> haversine(lat, lon, d.getEnlem(), d.getBoylam())))
                .limit(N)
                .collect(Collectors.toList());
    }


}
