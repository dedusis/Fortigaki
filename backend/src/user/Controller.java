package backend.src.user;

import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class Controller {
    private static final Logger logger = Logger.getLogger(Controller.class.getName());

    private static final Service userService = new Service();

    // GET /user?id=1
    public static void getUser(HttpExchange exchange) throws IOException {
        logger.info("GET /user request received");

        try {
            String query = exchange.getRequestURI().getQuery(); // id=1
            int id = Integer.parseInt(query.split("id=")[1]);

            Model user = userService.getUserById(id);

            if (user == null) {
                sendXml(exchange, 404, "<error>User not found</error>");
                logger.warning("User not found: id=" + id);
                return;
            }

            String xml = "<user>" +
                    "<id>" + user.getId() + "</id>" +
                    "<name>" + escapeXml(user.getName()) + "</name>" +
                    "<email>" + escapeXml(user.getEmail()) + "</email>" +
                    "</user>";

            sendXml(exchange, 200, xml);

        } catch (Exception e) {
            e.printStackTrace();
            sendXml(exchange, 500, "<error>Server error</error>");
        }
    }

    // POST /user
    public static void createUser(HttpExchange exchange) throws IOException {
        logger.info("POST /user request received");

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(exchange.getRequestBody());
            doc.getDocumentElement().normalize();

            String name = doc.getElementsByTagName("name").item(0).getTextContent();
            String email = doc.getElementsByTagName("email").item(0).getTextContent();
            String password = doc.getElementsByTagName("password").item(0).getTextContent();

            Model user = new Model();
            user.setName(name);
            user.setEmail(email);
            user.setPassword(password);

            if (userService.createUser(user)) {
                sendXml(exchange, 201, "<status>created</status>");
            } else {
                sendXml(exchange, 500, "<error>DB error</error>");
            }

            logger.info("Parsed name: " + name);

        } catch (Exception e) {
            e.printStackTrace();
            sendXml(exchange, 400, "<error>Invalid XML</error>");
        }
    }

    // Helpers

    private static void sendXml(HttpExchange exchange, int status, String xml) throws IOException {
        byte[] out = xml.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set("Content-Type", "application/xml; charset=UTF-8");
        exchange.sendResponseHeaders(status, out.length);

        try (OutputStream os = exchange.getResponseBody()) {
            os.write(out);
        }
    }

    private static String escapeXml(String s) {
        if (s == null)
            return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }
}
