import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

class timeRead {
    public static void main(String[] args) throws UnknownHostException, IOException {
        StringBuilder time;
        try (
            // connect to time.nist.gov port 13
            Socket socket = new Socket("time.nist.gov", 13)) {
            time = new StringBuilder();
            InputStreamReader reader = new InputStreamReader(socket.getInputStream(), "ASCII");
            int c = reader.read();
            while (c != -1) {
                time.append((char) c);
                c = reader.read();
            }   System.out.println("Raw ASCII from NIST:");
            System.out.println(time);
        }

        // === Extract and convert UTC time ===
        String result = time.toString().trim();
        String[] parts = result.split(" ");
        if (parts.length >= 3) {
            String date = parts[1]; // e.g. 25-10-23
            String clock = parts[2]; // e.g. 04:35:36

            // Parse into LocalDateTime
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy HH:mm:ss");
            LocalDateTime utcTime = LocalDateTime.parse(date + " " + clock, formatter);

            // Attach UTC timezone, then convert to Asia/Jakarta (WIB)
            ZonedDateTime utcZoned = utcTime.atZone(ZoneId.of("UTC"));
            ZonedDateTime wibZoned = utcZoned.withZoneSameInstant(ZoneId.of("Asia/Jakarta"));

            System.out.println("\nConverted to Local Time (WIB, UTC+7):");
            System.out.println(wibZoned.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss z")));
        } else {
            System.out.println("Could not parse NIST time output properly.");
        }
    }
}