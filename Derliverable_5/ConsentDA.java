package dataaccess;

import domain.ParentsConsent;
import java.sql.*;

public class ConsentDA {
    
    public void save(ParentsConsent c) throws SQLException {
        int playerID = c.getPlayer().getPlayerID();
        int clubID = c.getClub().getClubID();
        try (Connection con = DBConnection.get()) {
            con.setAutoCommit(false);
            try {
                int no;
                try (PreparedStatement ps = con.prepareStatement(
                        "SELECT ISNULL(MAX(consent_no), 0) + 1 FROM consent WITH (UPDLOCK, HOLDLOCK) WHERE player_id = ?")) {
                    ps.setInt(1, playerID);
                    try (ResultSet rs = ps.executeQuery()) {
                        rs.next();
                        no = rs.getInt(1);
                    }
                }
                run(con, "INSERT INTO consent (player_id, consent_no, parent_id, consent_date, consent_status) VALUES (?, ?, ?, ?, 'active')",
                    playerID, no, c.getPlayer().getParent().getParentID(),
                    Date.valueOf(c.getDate()));
                run(con, "INSERT INTO consent_use (player_id, consent_no, purpose) VALUES (?, ?, 'sharing')",
                    playerID, no);
                int updated = run(con, "UPDATE club_permission SET consent_no = ? WHERE player_id = ? AND club_id = ?",
                    no, playerID, clubID);
                if (updated == 0) {
                    run(con, "INSERT INTO club_permission (player_id, club_id, consent_no, purpose) VALUES (?, ?, ?, 'sharing')",
                        playerID, clubID, no);
                }
                con.commit();
                c.setConsentID(no);
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    private int run(Connection con, String sql, Object... values) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < values.length; i++) ps.setObject(i + 1, values[i]);
            return ps.executeUpdate();
        }
    }
}