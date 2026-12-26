package dataaccess;
import domain.PartnerClub;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class PartnerClubDA  {
    public List<PartnerClub> findAll() throws SQLException {
        List<PartnerClub> clubs = new ArrayList<>();
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM partner_club ORDER BY club_name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) clubs.add(read(rs));
        }
        return clubs;
    }

    public PartnerClub findByID(int clubID) throws SQLException {
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM partner_club WHERE club_id = ?")) {
            ps.setInt(1, clubID);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? read(rs) : null;
            }
        }
    }

    private PartnerClub read(ResultSet rs) throws SQLException {
        return new PartnerClub(rs.getInt("club_id"), rs.getString("club_name"), null);
    }
}