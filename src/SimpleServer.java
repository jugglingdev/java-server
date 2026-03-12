import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;

public class SimpleServer {

    public static void main(String[] args) throws Exception {

        // Create port on server 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Create route
        server.createContext("/hello", exchange -> {

            String response = "Hello from Java!";

            exchange.sendResponseHeaders(200, response.length());

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        });

        // Start server
        server.start();

        System.out.println("Server running at http://localhost:8080");
    }
}