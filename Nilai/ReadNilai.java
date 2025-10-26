import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadNilai {
    public static void main(String[] args) {
        String fileName = "Nilai.txt";

        try {
            File file = new File(fileName);
            Scanner reader = new Scanner(file);

            System.out.println("Angka yang lebih besar dari 80:");
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                try {
                    int angka = Integer.parseInt(line.trim());
                    if (angka > 80) {
                        System.out.println(angka);
                    }
                } catch (NumberFormatException e) {
                    // if row are not integer, skip
                }
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan: " + e.getMessage());
        }
    }
}