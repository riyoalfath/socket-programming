
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;

class inetAddr {
    public static void main(String[] args) {
        try {
            InetAddress[] address = InetAddress.getAllByName("www.google.com");
            System.out.println(Arrays.toString(address));

            // InetAddress address = InetAddress.getByName("www.google.com");
            // System.out.println(address);
        }

        catch (UnknownHostException ex) {
            System.out.println("cannot find google");
        }
    }
}