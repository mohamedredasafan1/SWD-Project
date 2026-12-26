package dataaccess;

import domain.TrialSession;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrialSessionDA {
    public void save(TrialSession s) throws SQLException {
        String sql = """
            INSERT INTO trial (trial_id, trial_date, track, session_name, welfare_id, welfare_role)
            OUTPUT inserted.trial_id
            SELECT (SELECT ISNULL(MAX(trial_id), 0) + 1 FROM trial WITH (UPDLOCK, HOLDLOCK)),
                   ?, ?, ?, (SELECT MIN(staff_id) FROM staff WHERE staff_role = 'welfare officer'),
                   'welfare officer'""";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(s.getDate()));
            ps.setString(2, s.getTrack().toLowerCase());
            ps.setString(3, s.getLocation());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                s.setSessionID(rs.getInt(1));
            }
        }
    }

    public TrialSession findByID(int sessionID) throws SQLException {
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM trial WHERE trial_id = ?")) {
            ps.setInt(1, sessionID);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? read(rs) : null;
            }
        }
    }

    public List<TrialSession> findAvailable(String track, int excludeSessionID) throws SQLException {
        String sql = """
            SELECT * FROM trial t
            WHERE track = ? AND trial_id <> ? AND trial_date >= CAST(GETDATE() AS date)
              AND (SELECT COUNT(*) FROM invitation i WHERE i.trial_id = t.trial_id) < 20""";
        List<TrialSession> list = new ArrayList<>();
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, track.toLowerCase());
            ps.setInt(2, excludeSessionID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(read(rs));
            }
        }
        return list;
    }

    public void update(TrialSession s) throws SQLException {
        String sql = "UPDATE trial SET trial_date = ?, session_name = ? WHERE trial_id = ?";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(s.getDate()));
            ps.setString(2, s.getLocation());
            ps.setInt(3, s.getSessionID());
            ps.executeUpdate();
        }
    }

    public boolean hasWelfareOfficer(int sessionID) throws SQLException {
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT 1 FROM trial WHERE trial_id = ? AND welfare_id IS NOT NULL")) {
            ps.setInt(1, sessionID);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private TrialSession read(ResultSet rs) throws SQLException {
        TrialSession s = new TrialSession(rs.getDate("trial_date").toLocalDate(),
            rs.getString("session_name"),
            rs.getString("track").equalsIgnoreCase("women") ? "Women" : "Men");
        s.setSessionID(rs.getInt("trial_id"));
        return s;
    }
}