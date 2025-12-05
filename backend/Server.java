package backend;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import backend.src.router.Routes;
import backend.src.config.LoggerConfig;
import java.util.logging.Logger;

public class Server {
    private static final Logger logger = Logger.getLogger(Server.class.getName());

    public static void main(String[] args) throws IOException {
        LoggerConfig.setup();
        logger.info("Logger initialized");

        // Server in port 8000
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

        // route GET
        Routes.registerRoutes(server);
        logger.info("Routes registered");

        server.setExecutor(null);
        server.start();
        logger.info("Server is running on http://localhost:8000");
    }
}