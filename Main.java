import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Persiapan Data Mobil
        ArrayList<Kendaraan> listMobil = new ArrayList<>();
        listMobil.add(new MobilEkonomi("Toyota Avanza", "B 1234 ABC", 350000));
        listMobil.add(new MobilMewah("Porsche 911", "L 1111 LUX", 5000000));
        listMobil.add(new MobilEkonomi("Honda Brio", "D 5678 EFG", 300000));

        DecimalFormat df = new DecimalFormat("#,###,###");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd MMMM yyyy, HH:mm");

        // Membuat Jendela Utama (Frame)
        JFrame frame = new JFrame("Sistem Rental Mobil 2026");
        frame.setSize(450, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(0, 1, 10, 10)); // Tata letak satu kolom

        // Komponen Input
        // 1. Inisialisasi Label dan TextField
        JLabel lblHP = new JLabel("Nomor HP:");
        JTextField txtHP = new JTextField();

// 2. Mengubah Warna Kolom Nomor HP
// Kamu bisa pilih salah satu warna di bawah ini:
        txtHP.setBackground(new Color(230, 255, 230)); // Warna Hijau Pastel (Lembut)
// txtHP.setBackground(Color.YELLOW);         // Warna Kuning Terang

// 3. Mengubah Warna Tulisan (Opsional)
        txtHP.setForeground(Color.BLACK);
// 4. Mengatur Font agar lebih jelas (Opsional)
        txtHP.setFont(new Font("Arial", Font.BOLD, 12));
// Deklarasi komponen input
        // 1. Deklarasi Pilihan Mobil (ComboBox)
        // --- MULAI DI BARIS 41 ---
// 1. Deklarasi (Cukup tulis SEKALI di sini saja)
        String[] daftarMobil = {"Toyota Avanza", "Porsche 911", "Honda Brio"};
        JComboBox<String> ComboMobil = new JComboBox<>(daftarMobil);
        JTextField txtNama = new JTextField();
        JTextField txtNoHp = new JTextField();
        JTextField txtDurasi = new JTextField();
        JTextField txtDeposit = new JTextField();
        JButton btnProses = new JButton("CETAK STRUK"); // Tambahkan ini agar btnProses tidak merah

// 2. MEMBERI WARNA (Variasi untuk PPT baru)
        txtNama.setBackground(new Color(235, 245, 255));    // Biru Muda
        txtNoHp.setBackground(new Color(255, 255, 204));    // Kuning Pastel
        txtDurasi.setBackground(new Color(230, 255, 230));  // Hijau Muda
        txtDeposit.setBackground(new Color(255, 230, 230)); // Merah Muda

// 3. Masukkan ke Frame
        frame.add(new JLabel(" Nama Penyewa:")); frame.add(txtNama);
        frame.add(new JLabel(" Nomor HP:")); frame.add(txtNoHp);
        frame.add(new JLabel(" Pilih Unit:")); frame.add(ComboMobil);
        frame.add(new JLabel(" Durasi Sewa:")); frame.add(txtDurasi);
        frame.add(new JLabel(" Uang Jaminan:")); frame.add(txtDeposit);
        frame.add(new JLabel("")); frame.add(btnProses); // Pasang tombol ke jendela
        frame.add(txtDurasi);
        frame.add(new JLabel(" Uang Jaminan (Rp):"));
        frame.add(txtDeposit);
// --- SELESAI DI BARIS 65 ---

// 3. MEMBERI WARNA (Agar bervariasi dari PPT sebelumnya)
        txtNama.setBackground(new Color(230, 242, 255));    // Biru Muda
        txtNoHp.setBackground(new Color(255, 255, 204));    // Kuning Pastel
        txtDurasi.setBackground(new Color(230, 255, 230));  // Hijau Muda

        frame.add(txtNoHp);

        frame.add(new JLabel(" Pilih Unit:"));
        frame.add(ComboMobil); // Sekarang ComboMobil sudah dikenal (tidak merah lagi)

        frame.add(new JLabel(" Durasi Sewa (Hari):"));
        frame.add(txtDurasi);

        frame.add(new JLabel(" Uang Jaminan (Rp):"));
        frame.add(txtDeposit);

// --- SELESAI DI BARIS 65 ---



        frame.add(new JLabel(" Nomor HP:"));
        frame.add(txtNoHp); // Menambahkan kolom HP yang sudah diwarnai

        frame.add(new JLabel(" Pilih Unit:"));


        // Aksi saat Tombol diklik
        btnProses.addActionListener(e -> {
            try {
                String nama = txtNama.getText();
                String noHp = txtNoHp.getText();
                int durasi = Integer.parseInt(txtDurasi.getText());
                double deposit = Double.parseDouble(txtDeposit.getText());
                int index = ComboMobil.getSelectedIndex();

                Kendaraan mobil = listMobil.get(index);
                double biayaSewa = mobil.hitungTotalSewa(durasi);
                double total = biayaSewa + deposit;

                // Munculkan Struk dalam Pop-up
                String struk = "========== STRUK RENTAL ==========\n" +
                        "Waktu: " + LocalDateTime.now().format(dtf) + "\n" +
                        "Penyewa: " + nama.toUpperCase() + "\n" +
                        "Unit: " + mobil.getMerk() + "\n" +
                        "Durasi: " + durasi + " Hari\n" +
                        "----------------------------------\n" +
                        "Biaya Sewa: Rp " + df.format(biayaSewa) + "\n" +
                        "Jaminan: Rp " + df.format(deposit) + "\n" +
                        "----------------------------------\n" +
                        "TOTAL BAYAR: Rp " + df.format(total) + "\n" +
                        "==================================";

                JOptionPane.showMessageDialog(frame, struk, "Transaksi Berhasil", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Input tidak valid! Pastikan durasi dan jaminan berupa angka.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Menampilkan Jendela di tengah layar
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}