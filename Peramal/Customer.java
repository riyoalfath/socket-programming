import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.ConnectException;

/**
 * CustomerClient (Client)
 * Program ini memiliki GUI dengan satu tombol dan satu text area.
 * Saat tombol diklik, program akan terhubung ke Peramal,
 * menerima ramalan, dan menampilkannya di text area.
 */
public class Customer extends JFrame {

    // Alamat server (localhost artinya komputer yang sama)
    private static final String SERVER_ADDRESS = "localhost"; // atau "127.0.0.1"
    // Port server yang harus sama dengan di PeramalServer
    private static final int SERVER_PORT = 49750;

    private JButton ramalButton;
    private JTextArea hasilArea;

    public Customer() {
        // --- Setup GUI ---
        setTitle("Aplikasi Ramal Harimu");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Menampilkan jendela di tengah layar

        // Inisialisasi komponen
        ramalButton = new JButton("✨ Ramal Nasibku ✨");
        ramalButton.setFont(new Font("Arial", Font.BOLD, 16));
        
        hasilArea = new JTextArea(10, 30);
        hasilArea.setEditable(false);
        hasilArea.setLineWrap(true);
        hasilArea.setWrapStyleWord(true);
        hasilArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        hasilArea.setText("Selamat datang!\nKlik tombol di bawah untuk melihat ramalan nasib Anda hari ini.");

        // Tambahkan scrollbar jika teks terlalu panjang
        JScrollPane scrollPane = new JScrollPane(hasilArea);

        // --- Tata Letak (Layout) ---
        setLayout(new BorderLayout(10, 10)); // Jarak antar komponen
        
        // Beri padding (jarak) di sekitar komponen
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(ramalButton, BorderLayout.SOUTH);
        
        add(mainPanel);

        // --- Tambahkan Aksi (Action Listener) pada Tombol ---
        ramalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Panggil metode untuk mendapatkan ramalan
                dapatkanRamalan();
            }
        });
    }

    /**
     * Metode ini dieksekusi saat tombol "Ramal Nasibku" diklik.
     */
    private void dapatkanRamalan() {
        // Nonaktifkan tombol saat proses berlangsung
        ramalButton.setEnabled(false);
        hasilArea.setText("Menghubungi peramal...\nMohon tunggu sebentar... ⏳");

        // Proses jaringan (koneksi socket) TIDAK BOLEH dijalankan di Event Dispatch Thread (EDT)
        // karena akan membuat GUI "freeze" atau "hang".
        // Kita gunakan SwingWorker untuk menjalankan tugas jaringan di background thread.
        
        SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {
            
            @Override
            protected String doInBackground() throws Exception {
                // Kode ini berjalan di background thread
                // try-with-resources akan menutup Socket dan BufferedReader secara otomatis
                try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                    
                    // Membaca satu baris teks (ramalan) dari server
                    String ramalan = in.readLine();
                    return ramalan;
                }
            }

            @Override
            protected void done() {
                // Kode ini berjalan di EDT setelah doInBackground() selesai
                try {
                    // get() mengambil hasil return dari doInBackground()
                    String hasil = get(); 
                    hasilArea.setText("🌟 Hasil Ramalan Anda Hari Ini 🌟\n\n" + hasil);
                } catch (Exception e) {
                    // Tangani jika terjadi error (misal: server mati atau koneksi ditolak)
                    if (e.getCause() instanceof ConnectException) {
                        hasilArea.setText("Gagal terhubung! 🚫\n\nPastikan program 'PeramalServer' sudah Anda jalankan.");
                    } else {
                        hasilArea.setText("Terjadi error:\n" + e.getMessage());
                    }
                } finally {
                    // Aktifkan kembali tombolnya, baik berhasil maupun gagal
                    ramalButton.setEnabled(true);
                }
            }
        };

        // Mulai jalankan SwingWorker
        worker.execute();
    }

    /**
     * Main method untuk menjalankan GUI Client.
     */
    public static void main(String[] args) {
        // Menjalankan GUI di Event Dispatch Thread (EDT) adalah best practice
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CustomerClient().setVisible(true);
            }
        });
    }
}