package app.util;

import app.model.Durak;
import app.model.Edge;
import app.model.Aktarma;
import com.google.gson.*;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import app.model.Arac;
import app.model.Otobus;
import app.model.Tramvay;
import app.model.Taksi;


public class JsonReader {

    private String path;
    private JsonObject root;

    public JsonReader(String path) {
        this.path = path;
        try {
            FileReader reader = new FileReader(path);
            this.root = JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Durak> getDuraklar() {
        List<Durak> list = new ArrayList<>();
        JsonArray duraklarArray = root.getAsJsonArray("duraklar");
        for (JsonElement elem : duraklarArray) {
            JsonObject obj = elem.getAsJsonObject();
            Durak durak = new Durak(
                    obj.get("ad").getAsString(),
                    obj.get("enlem").getAsDouble(),
                    obj.get("boylam").getAsDouble(),
                    obj.has("tip") && !obj.get("tip").isJsonNull() ? obj.get("tip").getAsString() : "bus"
            );
            list.add(durak);
        }
        return list;
    }

    public List<Edge> getKenarlar() {
        List<Edge> list = new ArrayList<>();
        JsonArray kenarlarArray = root.getAsJsonArray("kenarlar");

        for (JsonElement elem : kenarlarArray) {
            JsonObject obj = elem.getAsJsonObject();

            String kaynak = obj.get("kaynak").getAsString();
            String hedef = obj.get("hedef").getAsString();
            double mesafe = obj.get("mesafe").getAsDouble();
            int sure = obj.get("sure").getAsInt();
            double ucret = obj.get("ucret").getAsDouble();
            String tip = obj.has("tip") && !obj.get("tip").isJsonNull()
                    ? obj.get("tip").getAsString()
                    : "bus";


            Arac arac;

            switch (tip) {
                case "tram":
                    arac = new Tramvay(ucret, mesafe, sure);
                    break;
                case "taxi":
                    // Sabit açılış ve km başı ücretlerini JSON'dan okuyorsan, burada değiştir
                    arac = new Taksi(mesafe, sure, 10.0, 4.0);
                    break;
                case "walk":
                    arac = new Arac("walk", 0.0, mesafe, sure) {
                        @Override
                        public double ucretHesapla() {
                            return 0.0;
                        }
                    };
                    break;
                default: // bus
                    arac = new Otobus(ucret, mesafe, sure);
                    break;
            }

            list.add(new Edge(kaynak, hedef, arac));
        }

        return list;
    }


    public List<Aktarma> getAktarmalar() {
        List<Aktarma> list = new ArrayList<>();
        JsonArray aktarmaArray = root.has("aktarmalar") ? root.getAsJsonArray("aktarmalar") : new JsonArray();

        for (JsonElement elem : aktarmaArray) {
            JsonObject obj = elem.getAsJsonObject();
            Aktarma aktarma = new Aktarma(
                    obj.get("kaynakDurak").getAsString(),
                    obj.get("hedefDurak").getAsString(),
                    obj.get("sure").getAsDouble(),
                    obj.get("ucret").getAsDouble()
            );
            list.add(aktarma);
        }

        return list;
    }
}
