import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WriteNilai {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fileName = "Nilai.txt";

        try {
            FileWriter writer = new FileWriter(fileName);
            System.out.println("Masukkan 30 angka integer:");

            for (int i = 0; i < 30; i++) {
                System.out.print("Angka ke-" + (i + 1) + ": ");
                int angka = scanner.nextInt();
                writer.write(angka + "\n");
            }

            writer.close();
            System.out.println("\nData berhasil disimpan ke " + fileName);

        } catch (IOException e) {
            System.out.println("Terjadi error saat menulis file: " + e.getMessage());
        }

        scanner.close();
    }
}