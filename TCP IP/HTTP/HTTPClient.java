import java.io.*;
import java.net.*;
import java.util.Scanner;

public class HTTPClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String msg = sc.nextLine();

        URL url = new URL("http://127.0.0.1:50100/");
        HttpURLConnection c = (HttpURLConnection) url.openConnection();
        c.setRequestMethod("POST");
        c.setDoOutput(true);

        OutputStream os = c.getOutputStream();
        os.write(msg.getBytes());
        os.close();

        BufferedReader in = new BufferedReader(new InputStreamReader(c.getInputStream()));
        System.out.println("FROM SERVER: " + in.readLine());
        in.close();
        c.disconnect();
    }
}