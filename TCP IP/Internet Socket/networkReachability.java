
import java.io.IOException;
import java.net.InetAddress;

class networkReachability {
    public static void main(String[] args) {
        String[] hosts = {
            "www.google.com",
            "www.github.com",
            "localhost",
            "10.9.56.1" // local gateway
        };

        for (String host : hosts) {
            try {
                InetAddress address = InetAddress.getByName(host);

                // Try to reach with 3 second timeout
                boolean reachable = address.isReachable(3000);

                System.out.println(host + " is " +
                (reachable ? "reachable" : "unreacheable"));
            }

            catch (IOException ex) {
                System.out.println(host + " - Error: " +
                ex.getMessage());
            }
        }
    }
}