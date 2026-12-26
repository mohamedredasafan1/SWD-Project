package dataaccess;

import domain.TrialInvitation;
import java.sql.*;

public class TrialInvitation {
    public void save(TrialInvitation inv, int sessionID) throws SQLException {
        String sql = "INSERT INTO invitation (trial_id, player_id, response, needs_travel) VALUES (?, ?, 'pending', 0)";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, sessionID);
            ps.setInt(2, inv.getPlayer().getPlayerID());
            ps.executeUpdate();
        }
    }

    public int countBySession(int sessionID) throws SQLException {
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM invitation WHERE trial_id = ?")) {
            ps.setInt(1, sessionID);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }
}