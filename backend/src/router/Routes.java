package backend.src.router;

import com.sun.net.httpserver.HttpServer;
import backend.src.user.UserRouter;

public class Routes {
    public static void registerRoutes(HttpServer server) {
        UserRouter.register(server);
    }
}
