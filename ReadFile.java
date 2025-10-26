
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadFile {
    public static void main(String[] args) {
        File myFile = new File ("newFile.txt");
        FileInputStream fin;

        try {
            fin = new FileInputStream (myFile);
        }

        catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan");
            return;
        }

        try {
            int x = fin.read();
            while (x != -1) {
                System.out.println(x);
                x = fin.read();
            }
        }

        catch (IOException e) {
            System.out.println("File error");
        }
    }
}