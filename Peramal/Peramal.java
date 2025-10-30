import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

/**
 * PeramalServer (Server)
 * Program ini berjalan di console, membuka port 49750, dan menunggu koneksi.
 * Saat customer terhubung, server akan mengirim satu ramalan acak lalu menutup koneksi.
 */
public class Peramal {

    // Port yang digunakan
    private static final int PORT = 49750;
    
    // Daftar ramalan yang akan dikirim
    private static final String[] RAMALAN = {
        "Ketiban sial",
        "Dapat Rezeki",
        "Jatuh ke got",
        "Dikirimin makanan",
        "Menang Undian",
        "Biasa aj",
        "Kehujanan"
    };
    
    // Objek untuk menghasilkan angka acak
    private static final Random random = new Random();

    public static void main(String[] args) {
        // Menggunakan try-with-resources agar ServerSocket otomatis ditutup
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("---------------------------------");
            System.out.println("Server Peramal telah aktif...");
            System.out.println("Menunggu customer di port " + PORT + " 🔮");
            System.out.println("---------------------------------");

            // Loop tak terbatas untuk terus melayani customer baru
            while (true) {
                // .accept() akan berhenti (blocking) sampai ada customer yang terhubung
                try (Socket clientSocket = serverSocket.accept()) {
                    System.out.println("\n[INFO] Customer terhubung dari: " + clientSocket.getInetAddress().getHostAddress());

                    // 1. Pilih ramalan secara acak
                    String hasilRamalan = getRandomRamalan();

                    // 2. Kirim ramalan ke customer
                    // Gunakan PrintWriter untuk mengirim String dengan mudah
                    // 'true' artinya autoflush, pesan langsung dikirim
                    PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                    out.println(hasilRamalan);

                    System.out.println("[INFO] Mengirim ramalan: \"" + hasilRamalan + "\"");

                    // 3. Tutup koneksi
                    // Socket dan PrintWriter otomatis ditutup oleh try-with-resources
                    System.out.println("[INFO] Ramalan terkirim, koneksi ditutup.");

                } catch (IOException e) {
                    System.err.println("Error saat menangani koneksi customer: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.err.println("Gagal menjalankan server di port " + PORT + ": " + e.getMessage());
            System.err.println("Pastikan port tidak sedang dipakai oleh aplikasi lain.");
        }
    }

    /**
     * memilih satu string ramalan secara acak dari array.
     * @return string ramalan acak
     */
    private static String getRandomRamalan() {
        int index = random.nextInt(RAMALAN.length);
        return RAMALAN[index];
    }
}