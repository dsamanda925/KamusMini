
import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class Main {

    private static HashMap<String, String> kamus = new HashMap<>();

    public static void main(String[] args) {

        // Memasukkan 100 kosakata ke dalam HashMap
        String[][] data = {
                {"apple", "apel"}, {"book", "buku"},
                {"water", "air"}, {"house", "rumah"},
                {"school", "sekolah"}, {"teacher", "guru"},
                {"student", "siswa"}, {"table", "meja"},
                {"chair", "kursi"}, {"door", "pintu"},
                {"window", "jendela"}, {"car", "mobil"},
                {"motorcycle", "sepeda motor"}, {"bicycle", "sepeda"},
                {"food", "makanan"}, {"rice", "nasi"},
                {"bread", "roti"}, {"milk", "susu"},
                {"coffee", "kopi"}, {"tea", "teh"},
                {"cat", "kucing"}, {"dog", "anjing"},
                {"bird", "burung"}, {"fish", "ikan"},
                {"horse", "kuda"}, {"cow", "sapi"},
                {"chicken", "ayam"}, {"duck", "bebek"},
                {"elephant", "gajah"}, {"lion", "singa"},
                {"sun", "matahari"}, {"moon", "bulan"},
                {"star", "bintang"}, {"sky", "langit"},
                {"cloud", "awan"}, {"rain", "hujan"},
                {"wind", "angin"}, {"fire", "api"},
                {"earth", "bumi"}, {"tree", "pohon"},
                {"flower", "bunga"}, {"grass", "rumput"},
                {"leaf", "daun"}, {"fruit", "buah"},
                {"vegetable", "sayuran"}, {"orange", "jeruk"},
                {"banana", "pisang"}, {"mango", "mangga"},
                {"grape", "anggur"}, {"watermelon", "semangka"},
                {"red", "merah"}, {"blue", "biru"},
                {"green", "hijau"}, {"yellow", "kuning"},
                {"black", "hitam"}, {"white", "putih"},
                {"purple", "ungu"}, {"pink", "merah muda"},
                {"brown", "cokelat"}, {"gray", "abu-abu"},
                {"one", "satu"}, {"two", "dua"},
                {"three", "tiga"}, {"four", "empat"},
                {"five", "lima"}, {"six", "enam"},
                {"seven", "tujuh"}, {"eight", "delapan"},
                {"nine", "sembilan"}, {"ten", "sepuluh"},
                {"morning", "pagi"}, {"afternoon", "siang"},
                {"evening", "sore"}, {"night", "malam"},
                {"today", "hari ini"}, {"tomorrow", "besok"},
                {"yesterday", "kemarin"}, {"happy", "senang"},
                {"sad", "sedih"}, {"angry", "marah"},
                {"beautiful", "cantik"}, {"handsome", "tampan"},
                {"big", "besar"}, {"small", "kecil"},
                {"long", "panjang"}, {"short", "pendek"},
                {"fast", "cepat"}, {"slow", "lambat"},
                {"hot", "panas"}, {"cold", "dingin"},
                {"eat", "makan"}, {"drink", "minum"},
                {"sleep", "tidur"}, {"read", "membaca"},
                {"write", "menulis"}, {"walk", "berjalan"},
                {"run", "berlari"}, {"work", "bekerja"},
                {"play", "bermain"}, {"study", "belajar"}
        };

        for (String[] kata : data) {
            kamus.put(kata[0], kata[1]);
        }

        // Membuat jendela aplikasi
        JFrame frame = new JFrame("Kamus Mini Inggris - Indonesia");
        frame.setSize(450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel judul = new JLabel("KAMUS MINI", SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel petunjuk = new JLabel(
                "Masukkan kata Bahasa Inggris:",
                SwingConstants.CENTER
        );

        JTextField input = new JTextField();

        JButton tombolCari = new JButton("Terjemahkan");

        JLabel hasil = new JLabel(
                "Hasil terjemahan akan muncul di sini",
                SwingConstants.CENTER
        );

        tombolCari.addActionListener(e -> {
            String kata = input.getText().trim().toLowerCase();

            if (kata.isEmpty()) {
                JOptionPane.showMessageDialog(
                        frame,
                        "Masukkan kata terlebih dahulu!"
                );
                return;
            }

            String arti = kamus.get(kata);

            if (arti == null) {
                JOptionPane.showMessageDialog(
                        frame,
                        "Kata tidak ada di kamus",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
                hasil.setText("Kata tidak ditemukan");
            } else {
                hasil.setText("Arti: " + arti);
            }
        });

        panel.add(judul);
        panel.add(petunjuk);
        panel.add(input);
        panel.add(tombolCari);
        panel.add(hasil);

        frame.add(panel);
        frame.setVisible(true);
    }
}
