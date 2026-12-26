package dataaccess;

import domain.Parent;
import domain.Player;
import java.sql.*;

public class PlayerDA {
    public player findByID(int playerID) throws SQLException{
        string sql = """
            SELECT TOP 1 p.*, g.parent_id, g.parent_name,
                (SELECT MIN(phone) FROM parent_phone f WHERE f.parent_id = g.parent_id) AS phone
            FROM player p
            LEFT JOIN (SELECT gu.player_id, pa.* FROM guardian gu
                       JOIN parent pa ON pa.parent_id = gu.parent_id) g
                ON g.player_id = p.player_id
            WHERE p.player_id = ?
            ORDER BY g.parent_id""";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, playerID);
            try (ResultSet rs = ps.executeQuery()){
                if(!rs.next()) return null;
                int parentD = rs.getInt("parent_id");
                Parent parent = rs.wasNull() ? null : new Parent(parentID,
                    rs.getString("parent_name"), rs.getString("phone"), null);
                return new Player(playerID,
                    rs.getString("first_name") + " " + rs.getString("last_name"),
                    rs.getDate("birth_date").toLocalDate(),
                    rs.getString("gender").equalsIgnoreCase("f") ? "Female" : "Male",
                    rs.getString("player_position"),
                    "Active",
                    rs.getBoolean("verified"),
                    parent);
                }
            }
        }
    }
}
