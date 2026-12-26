package dataaccess;

import domain.Player;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class ShortListDA  {
    public List<Player> findShortlisted(String track) throws SQLException {
        String sql = """
            SELECT DISTINCT l.player_id FROM shortlist l
            JOIN scout s ON s.scout_id = l.scout_id
            WHERE s.track = ?""";
        List<Player> players = new ArrayList<>();
        PlayerDA playerDA = new PlayerDA();
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, track.toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) players.add(playerDA.findByID(rs.getInt(1)));
            }
        }
        return players;
    }
}