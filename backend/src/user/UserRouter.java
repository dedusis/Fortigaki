package backend.src.user;

import com.sun.net.httpserver.HttpServer;

import java.util.logging.Logger;

import com.sun.net.httpserver.HttpExchange;

public class UserRouter {
    public static void register(HttpServer server) {
        Controller UserController = new Controller();

        server.createContext("/user", (HttpExchange exchange) -> {
            Logger logger = Logger.getLogger("HTTP");
            logger.info(exchange.getRequestMethod() + " " + exchange.getRequestURI());

            String method = exchange.getRequestMethod();
            if ("GET".equalsIgnoreCase(method)) {
                Controller.getUser(exchange);
            } else if ("POST".equalsIgnoreCase(method)) {
                Controller.createUser(exchange);
            } else {
                exchange.sendResponseHeaders(405, -1); // mehtod not allowd
            }
        });
    }
}
