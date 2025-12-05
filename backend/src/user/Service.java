package backend.src.user;

import backend.src.config.DB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Logger;

public class Service {
    private static final Logger logger = Logger.getLogger(Service.class.getName());

    public Model getUserById(int id) {
        logger.info("Fetching user from DB. id= " + id);

        String sql = "SELECT id, name, email FROM users WHERE id = ?";
        try (Connection conn = DB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Model(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"));
            }

        } catch (Exception e) {
            logger.severe("DB ERROR: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public boolean createUser(Model user) {
        logger.info("Creating user in DB: " + user.getName());

        String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";

        try (Connection conn = DB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            logger.severe("DB ERROR: " + e.getMessage());
            return false;
        }
    }
}
