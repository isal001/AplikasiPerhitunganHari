package aplikasiperhitunganhari;

import javax.swing.*;

public class MainFrame {
    public static void main(String[] args) {
        // Gunakan SwingUtilities untuk thread aman
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Aplikasi Perhitungan Hari");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Tambahkan panel kamu ke dalam frame
            frame.getContentPane().add(new penghitunghari());

            frame.pack(); // sesuaikan ukuran otomatis
            frame.setLocationRelativeTo(null); // posisi di tengah layar
            frame.setVisible(true); // tampilkan frame
        });
    }
}
