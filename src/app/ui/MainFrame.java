package app.ui;

import app.model.*;
import app.service.*;
import app.util.JsonReader;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class MainFrame extends JFrame {

    private JTextField baslangicField;
    private JTextField hedefField;
    private JTextField kullaniciLatField;
    private JTextField kullaniciLonField;
    private JTextField hedefLatField;
    private JTextField hedefLonField;
    private JComboBox<String> yolcuComboBox;
    private JTextArea sonucArea;

    public MainFrame() {
        setTitle("Ulaşım Rota Sistemi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Giriş paneli
        JPanel inputPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        inputPanel.add(new JLabel("Başlangıç Durak:"));
        baslangicField = new JTextField();
        inputPanel.add(baslangicField);

        inputPanel.add(new JLabel("Hedef Durak:"));
        hedefField = new JTextField();
        inputPanel.add(hedefField);

        inputPanel.add(new JLabel("Şu anki Konum - Enlem:"));
        kullaniciLatField = new JTextField();
        inputPanel.add(kullaniciLatField);

        inputPanel.add(new JLabel("Şu anki Konum - Boylam:"));
        kullaniciLonField = new JTextField();
        inputPanel.add(kullaniciLonField);

        inputPanel.add(new JLabel("Hedef Konum - Enlem:"));
        hedefLatField = new JTextField();
        inputPanel.add(hedefLatField);

        inputPanel.add(new JLabel("Hedef Konum - Boylam:"));
        hedefLonField = new JTextField();
        inputPanel.add(hedefLonField);

        inputPanel.add(new JLabel("Yolcu Türü:"));
        yolcuComboBox = new JComboBox<>(new String[]{"Genel", "Öğrenci", "Yaşlı"});
        inputPanel.add(yolcuComboBox);

        JPanel buttonPanel = new JPanel();
        JButton alternatifButton = new JButton("Alternatifleri Göster");
        buttonPanel.add(alternatifButton);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        // Sonuç alanı
        sonucArea = new JTextArea();
        sonucArea.setEditable(false);
        sonucArea.setMargin(new Insets(10, 10, 10, 10));
        add(new JScrollPane(sonucArea), BorderLayout.SOUTH);

        alternatifButton.addActionListener(this::alternatifleriGoster);
    }

    private void alternatifleriGoster(ActionEvent e) {
        try {
            // JSON'dan verileri oku
            JsonReader reader = new JsonReader("src/resources/veriseti.json");
            List<Durak> duraklar = reader.getDuraklar();
            List<Edge> kenarlar = reader.getKenarlar();
            List<Aktarma> aktarmalar = reader.getAktarmalar();
            Graph graph = new Graph(duraklar, kenarlar, aktarmalar);

            String baslangic = baslangicField.getText().trim();
            String hedef = hedefField.getText().trim();

            String secilenYolcu = (String) yolcuComboBox.getSelectedItem(); // Yolcu türünü al
            Yolcu yolcu;

            // Yolcu türünü nesneye dönüştür
            if (secilenYolcu.equalsIgnoreCase("Öğrenci")) {
                yolcu = new Ogrenci("Ali");
            } else if (secilenYolcu.equalsIgnoreCase("Yaşlı")) {
                yolcu = new Yasli("Ayşe");
            } else {
                yolcu = new GenelYolcu("Ahmet");
            }

            StringBuilder sb = new StringBuilder();

            // Eğer enlem boylam boş değilse, konumdan konuma hesapla
            if (!kullaniciLatField.getText().isBlank() && !kullaniciLonField.getText().isBlank()
                    && !hedefLatField.getText().isBlank() && !hedefLonField.getText().isBlank()) {

                double kullaniciLat = Double.parseDouble(kullaniciLatField.getText());
                double kullaniciLon = Double.parseDouble(kullaniciLonField.getText());
                double hedefLat = Double.parseDouble(hedefLatField.getText());
                double hedefLon = Double.parseDouble(hedefLonField.getText());

                sb.append(KarmaUlasimService.hesaplaKarmaYol(graph, duraklar, kullaniciLat, kullaniciLon, hedefLat, hedefLon, yolcu));
            }

            // Eğer durak adları doldurulmuşsa, duraktan durağa hesapla
            else if (!baslangic.isBlank() && !hedef.isBlank()) {
                sb.append(UlasimAlternatifleriService.alternatifleriHesapla(graph, duraklar, baslangic, hedef, yolcu));
            }

            else {
                sb.append("⚠️ Lütfen ya durak bilgilerini ya da konum bilgilerini doldurunuz.");
            }

            sonucArea.setText(sb.toString());

        } catch (Exception ex) {
            ex.printStackTrace();
            sonucArea.setText("Bir hata oluştu: " + ex.getMessage());
        }
    }

}




