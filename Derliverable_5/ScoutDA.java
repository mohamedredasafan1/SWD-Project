package dataaccess;
import java.sql.*;
public class ScoutDA {
    public int countByTrack(String track) throws SQLException {
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM scout WHERE track = ?")) {
            ps.setString(1, track.toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }
}