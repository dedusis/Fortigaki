package backend;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import backend.src.router.Routes;

public class Server {
    public static void main(String[] args) throws IOException {
        // Server in port 8000
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

        // route GET
        Routes.registerRoutes(server);

        server.setExecutor(null);
        server.start();
        System.out.println("Server is running on http://localhost:8000");
    }
}